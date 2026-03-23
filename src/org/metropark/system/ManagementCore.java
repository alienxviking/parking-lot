package org.metropark.system;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ManagementCore {
    private final List<ParkingSpace> managedSpaces;
    private int tokenSequence = 0;

    public ManagementCore(List<ParkingSpace> managedSpaces) {
        this.managedSpaces = new ArrayList<>(managedSpaces);
    }

    /**
     * Finds and allocates the nearest available space compatible with the carrier.
     */
    public ValidationToken allocateSpace(TransportCarrier carrier, LocalDateTime entryTime,
                                        SpaceCategory targetCategory, String accessPointId) {
        ParkingSpace optimalSpace = null;
        int minimumOffset = Integer.MAX_VALUE;

        for (ParkingSpace space : managedSpaces) {
            if (!space.isAvailable()) continue;
            if (space.getCategory() != targetCategory) continue;
            if (!carrier.getCarrierType().isCompatibleWith(space.getCategory())) continue;

            int proximity = space.calculateProximity(accessPointId);
            if (proximity < minimumOffset) {
                minimumOffset = proximity;
                optimalSpace = space;
            }
        }

        if (optimalSpace == null) {
            throw new IllegalStateException("Capacity reached for " + targetCategory 
                + " category matching vehicle: " + carrier);
        }

        optimalSpace.reserve();
        tokenSequence++;
        String tokenId = "MP-" + tokenSequence;
        return new ValidationToken(tokenId, carrier, optimalSpace, entryTime);
    }

    /**
     * Processes the departure of a vehicle and calculates the stay fee.
     */
    public int processDeparture(ValidationToken token, LocalDateTime exitTime) {
        int fee = FeeService.computeStayFee(token.getIssuedAt(), exitTime, token.getSpace().getCategory());
        token.getSpace().vacate();
        return fee;
    }

    /**
     * Retrieves the current occupancy status across all space categories.
     */
    public Map<SpaceCategory, Integer> getLiveOccupancy() {
        Map<SpaceCategory, Integer> audit = new HashMap<>();
        for (SpaceCategory cat : SpaceCategory.values()) {
            audit.put(cat, 0);
        }
        for (ParkingSpace space : managedSpaces) {
            if (space.isAvailable()) {
                audit.put(space.getCategory(), audit.get(space.getCategory()) + 1);
            }
        }
        return audit;
    }
}
