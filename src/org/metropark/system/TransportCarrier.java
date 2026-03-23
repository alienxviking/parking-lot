package org.metropark.system;

public class TransportCarrier {
    private final String registrationId;
    private final CarrierType carrierType;

    public TransportCarrier(String registrationId, CarrierType carrierType) {
        this.registrationId = registrationId;
        this.carrierType = carrierType;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public CarrierType getCarrierType() {
        return carrierType;
    }

    @Override
    public String toString() {
        return String.format("%s [%s]", carrierType, registrationId);
    }
}
