package org.metropark.system;

import java.util.Collections;
import java.util.Map;
import java.util.HashMap;

public class ParkingSpace {
    private final String spaceId;
    private final SpaceCategory category;
    private final int level;
    private final Map<String, Integer> proximityMap;
    private boolean occupied;

    public ParkingSpace(String spaceId, SpaceCategory category, int level, Map<String, Integer> proximityMap) {
        this.spaceId = spaceId;
        this.category = category;
        this.level = level;
        this.proximityMap = new HashMap<>(proximityMap);
        this.occupied = false;
    }

    public String getSpaceId() {
        return spaceId;
    }

    public SpaceCategory getCategory() {
        return category;
    }

    public int getLevel() {
        return level;
    }

    public boolean isAvailable() {
        return !occupied;
    }

    public int calculateProximity(String accessPointId) {
        return proximityMap.getOrDefault(accessPointId, Integer.MAX_VALUE);
    }

    public void reserve() {
        this.occupied = true;
    }

    public void vacate() {
        this.occupied = false;
    }

    @Override
    public String toString() {
        return String.format("Space[%s] (Level: %d, Category: %s, Occupied: %b)", 
            spaceId, level, category, occupied);
    }
}
