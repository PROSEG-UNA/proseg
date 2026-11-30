package com.proseg.msvc_transport.dto.tourprocessing;

import java.util.List;
import java.util.UUID;

public record TourProcessingResourceEligibilityDto(List<Resource> drivers, List<Resource> vehicles) {

    public record Resource(UUID id, List<String> reasons) {
    }
}
