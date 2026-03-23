package org.metropark.system;

public class AccessPoint {
    private final String locationId;

    public AccessPoint(String locationId) {
        this.locationId = locationId;
    }

    public String getLocationId() {
        return locationId;
    }

    @Override
    public String toString() {
        return "AccessPoint-" + locationId;
    }
}
