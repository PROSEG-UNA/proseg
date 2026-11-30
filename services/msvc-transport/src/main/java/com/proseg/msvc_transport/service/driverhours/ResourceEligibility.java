package com.proseg.msvc_transport.service.driverhours;

import com.proseg.msvc_transport.entity.BorrowedVehicle;
import com.proseg.msvc_transport.entity.Driver;
import com.proseg.msvc_transport.entity.ExternalVehicle;
import com.proseg.msvc_transport.entity.ResourceType;
import com.proseg.msvc_transport.entity.TourProcessingDraftAssignment;
import com.proseg.msvc_transport.entity.Vehicle;
import com.proseg.msvc_transport.entity.VehicleType;
import com.proseg.msvc_transport.service.rules.TourAssignmentRules;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Stream;

public class ResourceEligibility {

    private static final String ACTIVE_STATUS = "ACTIVE";
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final TourProcessingDraftAssignment candidate;
    private final Integer passengers;
    private final Driver selectedDriver;
    private final Map<UUID, Vehicle> vehiclesById;
    private final List<TourProcessingDraftAssignment> others;

    public ResourceEligibility(
            TourProcessingDraftAssignment candidate,
            Integer passengers,
            Driver selectedDriver,
            Map<UUID, Vehicle> vehiclesById,
            List<TourProcessingDraftAssignment> others
    ) {
        this.candidate = candidate;
        this.passengers = passengers;
        this.selectedDriver = selectedDriver;
        this.vehiclesById = vehiclesById;
        this.others = others.stream()
                .filter(DriverHoursRules::isActive)
                .filter(DriverAutoAssigner::hasValidSchedule)
                .toList();
    }

    public List<String> internalDriverReasons(DriverAutoAssigner assigner, Driver driver) {
        return Stream.concat(
                        assigner.rejectionsFor(driver, candidate).stream().map(DriverRejection::message),
                        driverOverlaps(driver, ResourceType.BORROWED_VEHICLE))
                .distinct()
                .toList();
    }

    public List<String> borrowedDriverReasons(Driver driver, BorrowedVehicle selectedVehicle) {
        List<String> reasons = new ArrayList<>();
        if (!ACTIVE_STATUS.equalsIgnoreCase(driver.getStatus())) {
            reasons.add(DriverRejection.inactiveDriver(driver).message());
        }
        if (selectedVehicle != null && !canDrive(driver, selectedVehicle.getType())) {
            reasons.add(DriverRejection.incompatibleVehicle(driver).message());
        }
        driverOverlaps(driver, ResourceType.INTERNAL, ResourceType.BORROWED_VEHICLE).forEach(reasons::add);
        return reasons.stream().distinct().toList();
    }

    public List<String> internalVehicleReasons(Vehicle vehicle) {
        List<String> reasons = new ArrayList<>();
        if (!vehicle.isAvailable()) {
            reasons.add(unavailable(vehicle.getPlate()));
        }
        addCapacityReason(reasons, vehicle.getPlate(), vehicle.getCapacity());
        addDriverTypeReason(reasons, vehicle.getPlate(), vehicle.getType());
        addPlateConflicts(reasons, vehicle.getPlate(), true);
        return reasons;
    }

    public List<String> borrowedVehicleReasons(BorrowedVehicle vehicle) {
        List<String> reasons = new ArrayList<>();
        addCapacityReason(reasons, vehicle.getPlate(), vehicle.getCapacity());
        addDriverTypeReason(reasons, vehicle.getPlate(), vehicle.getType());
        addPlateConflicts(reasons, vehicle.getPlate(), true);
        return reasons;
    }

    public List<String> externalVehicleReasons(ExternalVehicle vehicle, Integer tourPassengers) {
        List<String> reasons = new ArrayList<>();
        if (!vehicle.isAvailable()) {
            reasons.add(unavailable(vehicle.getPlate()));
        }
        if (tourPassengers != null && tourPassengers < TourAssignmentRules.MIN_EXTERNAL_PASSENGERS) {
            reasons.add("La contratación externa requiere al menos " + TourAssignmentRules.MIN_EXTERNAL_PASSENGERS
                    + " pasajeros y esta gira lleva " + tourPassengers + ".");
        }
        addCapacityReason(reasons, vehicle.getPlate(), vehicle.getCapacity());
        addPlateConflicts(reasons, vehicle.getPlate(), false);
        return reasons;
    }

    private Stream<String> driverOverlaps(Driver driver, ResourceType... types) {
        List<ResourceType> included = List.of(types);
        return others.stream()
                .filter(other -> included.contains(other.getResourceType()))
                .filter(other -> driver.getId().equals(other.getDriverId()))
                .filter(other -> DriverHoursRules.toursOverlap(other, candidate))
                .map(other -> DriverRejection.overlap(driver, other).message());
    }

    private static String unavailable(String plate) {
        return "El vehículo " + plate + " no está disponible.";
    }

    private void addCapacityReason(List<String> reasons, String plate, Integer capacity) {
        if (capacity != null && passengers != null && passengers > capacity) {
            reasons.add("El vehículo " + plate + " tiene capacidad para " + capacity + " pasajeros y este viaje lleva "
                    + passengers + ".");
        }
    }

    private void addDriverTypeReason(List<String> reasons, String plate, VehicleType type) {
        if (selectedDriver != null && !canDrive(selectedDriver, type)) {
            reasons.add("El chofer " + selectedDriver.getName() + " no está habilitado para manejar el vehículo " + plate + ".");
        }
    }

    private void addPlateConflicts(List<String> reasons, String plate, boolean ownFleet) {
        String key = DriverHoursRules.comparablePlate(plate);
        others.stream()
                .filter(other -> DriverHoursRules.comparablePlate(plateOf(other)).equals(key))
                .filter(this::sharesCalendarDay)
                .map(other -> plateConflict(plate, other, ownFleet))
                .distinct()
                .forEach(reasons::add);
    }

    private String plateConflict(String plate, TourProcessingDraftAssignment other, boolean ownFleet) {
        boolean overlaps = DriverHoursRules.toursOverlap(other, candidate);
        if (overlaps && ownFleet && other.getResourceType() != ResourceType.EXTERNAL) {
            return "El vehículo " + plate + " ya está asignado a la gira " + other.getNumber() + " (del "
                    + LocalDateTime.of(other.getDepartureDate(), other.getDepartureTime()).format(DATE_TIME) + " al "
                    + LocalDateTime.of(other.getReturnDate(), other.getReturnTime()).format(DATE_TIME)
                    + "), que se cruza con las fechas de esta gira.";
        }
        LocalDate shared = other.getDepartureDate().isAfter(candidate.getDepartureDate())
                ? other.getDepartureDate() : candidate.getDepartureDate();
        return "El vehículo " + plate + " ya está asignado a la gira " + other.getNumber() + " el " + shared.format(DATE)
                + (overlaps ? " y los horarios se cruzan." : ".");
    }

    private boolean sharesCalendarDay(TourProcessingDraftAssignment other) {
        return !other.getDepartureDate().isAfter(candidate.getReturnDate())
                && !candidate.getDepartureDate().isAfter(other.getReturnDate());
    }

    private String plateOf(TourProcessingDraftAssignment assignment) {
        if (assignment.getResourceType() == ResourceType.BORROWED_VEHICLE && assignment.getBorrowedVehicle() != null) {
            return assignment.getBorrowedVehicle().getPlate();
        }
        if (assignment.getResourceType() == ResourceType.INTERNAL) {
            Vehicle vehicle = DriverHoursRules.assignedVehicle(assignment, vehiclesById);
            if (vehicle != null) {
                return vehicle.getPlate();
            }
        }
        return assignment.getVehicle();
    }

    private static boolean canDrive(Driver driver, VehicleType type) {
        return type == null || driver.getAllowedVehicleTypes().contains(type);
    }
}
