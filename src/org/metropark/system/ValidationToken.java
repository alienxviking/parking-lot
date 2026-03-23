package org.metropark.system;

import java.time.LocalDateTime;

public class ValidationToken {
    private final String tokenId;
    private final TransportCarrier carrier;
    private final ParkingSpace space;
    private final LocalDateTime issuedAt;

    public ValidationToken(String tokenId, TransportCarrier carrier, ParkingSpace space, LocalDateTime issuedAt) {
        this.tokenId = tokenId;
        this.carrier = carrier;
        this.space = space;
        this.issuedAt = issuedAt;
    }

    public String getTokenId() {
        return tokenId;
    }

    public TransportCarrier getCarrier() {
        return carrier;
    }

    public ParkingSpace getSpace() {
        return space;
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    @Override
    public String toString() {
        return String.format("Token#%s | %s | Space: %s (%s) | Issued: %s", 
            tokenId, carrier, space.getSpaceId(), space.getCategory(), issuedAt);
    }
}
