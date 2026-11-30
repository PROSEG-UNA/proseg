package com.proseg.msvc_transport.service.driverhours;

import com.proseg.msvc_transport.entity.BorrowedVehicle;
import com.proseg.msvc_transport.entity.Driver;
import com.proseg.msvc_transport.entity.ExternalVehicle;
import com.proseg.msvc_transport.entity.ResourceType;
import com.proseg.msvc_transport.entity.TourProcessingDraftAssignment;
import com.proseg.msvc_transport.entity.Vehicle;
import com.proseg.msvc_transport.entity.VehicleType;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static com.proseg.msvc_transport.service.driverhours.DriverHoursTestRows.sameDayTour;
import static org.assertj.core.api.Assertions.assertThat;

class ResourceEligibilityTest {

    private final Driver driver = Driver.builder()
            .id(UUID.randomUUID())
            .name("Ana")
            .status("ACTIVE")
            .allowedVehicleTypes(EnumSet.noneOf(VehicleType.class))
            .build();

    @Test
    void listsEveryReasonWhyAFleetVehicleCannotBeChosen() {
        Vehicle vehicle = Vehicle.builder().id(UUID.randomUUID()).plate("301-295").capacity(4)
                .type(VehicleType.values()[0]).available(false).build();
        TourProcessingDraftAssignment other = sameDayTour("200", "2026-05-06", "08:00", "12:00");
        other.setResourceType(ResourceType.INTERNAL);
        other.setVehicleId(vehicle.getId());

        List<String> reasons = eligibility(driver, 10, Map.of(vehicle.getId(), vehicle), other).internalVehicleReasons(vehicle);

        assertThat(reasons).hasSize(4);
        assertThat(reasons).anyMatch(reason -> reason.contains("no está disponible"));
        assertThat(reasons).anyMatch(reason -> reason.contains("capacidad para 4"));
        assertThat(reasons).anyMatch(reason -> reason.contains("Ana no está habilitado"));
        assertThat(reasons).anyMatch(reason -> reason.contains("gira 200") && reason.contains("se cruza"));
    }

    @Test
    void reportsBorrowedVehicleAndDriverConflicts() {
        BorrowedVehicle vehicle = BorrowedVehicle.builder().id(UUID.randomUUID()).plate("400-100").capacity(30).build();
        TourProcessingDraftAssignment other = sameDayTour("200", "2026-05-06", "13:00", "15:00");
        other.setResourceType(ResourceType.BORROWED_VEHICLE);
        other.setBorrowedVehicle(vehicle);
        other.setDriverId(driver.getId());
        TourProcessingDraftAssignment overlapping = sameDayTour("300", "2026-05-06", "08:00", "10:00");
        overlapping.setResourceType(ResourceType.INTERNAL);
        overlapping.setDriverId(driver.getId());
        ResourceEligibility eligibility = eligibility(null, 3, Map.of(), other, overlapping);

        assertThat(eligibility.borrowedVehicleReasons(vehicle))
                .singleElement().asString().contains("gira 200", "06/05/2026");
        assertThat(eligibility.borrowedDriverReasons(driver, vehicle))
                .hasSize(2)
                .anyMatch(reason -> reason.contains("gira 200"))
                .anyMatch(reason -> reason.contains("gira 300"));
    }

    @Test
    void reportsWhyAnExternalPlateCannotBeChosen() {
        ExternalVehicle vehicle = ExternalVehicle.builder().id(UUID.randomUUID()).provider("Anca").plate("HB4380").capacity(2).build();
        TourProcessingDraftAssignment other = sameDayTour("200", "2026-05-06", "08:00", "12:00");
        other.setResourceType(ResourceType.EXTERNAL);
        other.setVehicle("HB-4380");

        List<String> reasons = eligibility(null, 3, Map.of(), other).externalVehicleReasons(vehicle, 3);

        assertThat(reasons).hasSize(3);
        assertThat(reasons).anyMatch(reason -> reason.contains("al menos 5"));
        assertThat(reasons).anyMatch(reason -> reason.contains("capacidad para 2"));
        assertThat(reasons).anyMatch(reason -> reason.contains("gira 200") && reason.contains("horarios se cruzan"));
    }

    private ResourceEligibility eligibility(Driver selected, int passengers, Map<UUID, Vehicle> vehiclesById,
                                            TourProcessingDraftAssignment... others) {
        return new ResourceEligibility(sameDayTour("", "2026-05-06", "09:00", "14:00"), passengers, selected, vehiclesById,
                List.of(others));
    }
}
