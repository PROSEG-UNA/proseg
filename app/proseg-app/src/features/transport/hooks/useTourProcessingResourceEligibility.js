import { useMemo } from 'react';
import { useQuery } from '@tanstack/react-query';
import { queryKeys } from '../../../common/query';
import { fetchTourProcessingDraftResourceEligibility } from '../services/tourProcessing/tourProcessingService.js';

const NO_REASONS = new Map();
const NO_ELIGIBILITY = { drivers: NO_REASONS, vehicles: NO_REASONS };

function reasonsById(resources = []) {
    return new Map(resources.map((resource) => [resource.id, resource.reasons]));
}

function hasValidRange({ departureDate, departureTime, returnDate, returnTime }) {
    if (!departureDate || !departureTime || !returnDate || !returnTime) return false;
    return `${returnDate}T${returnTime}` > `${departureDate}T${departureTime}`;
}

export function useTourProcessingResourceEligibility(eligibility, enabled) {
    const draftId = eligibility?.draftId;
    const payload = {
        rowId: eligibility?.rowId ?? null,
        resourceType: eligibility?.resourceType || 'INTERNAL',
        driver: eligibility?.driver?.trim() || null,
        vehicle: eligibility?.vehicle?.trim() || null,
        borrowedVehicleId: eligibility?.borrowedVehicleId || null,
        passengers: Number(eligibility?.passengers) || null,
        tourPassengers: Number(eligibility?.tourPassengers) || null,
        departureDate: eligibility?.departureDate || null,
        departureTime: eligibility?.departureTime || null,
        returnDate: eligibility?.returnDate || null,
        returnTime: eligibility?.returnTime || null,
    };
    const { data } = useQuery({
        queryKey: queryKeys.transport.tourProcessingDraftResourceEligibility(draftId, payload),
        queryFn: () => fetchTourProcessingDraftResourceEligibility(draftId, payload),
        enabled: Boolean(enabled && draftId) && hasValidRange(payload),
    });

    return useMemo(
        () => (data
            ? { drivers: reasonsById(data.drivers), vehicles: reasonsById(data.vehicles) }
            : NO_ELIGIBILITY),
        [data],
    );
}
