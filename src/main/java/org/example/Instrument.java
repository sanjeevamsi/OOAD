package org.example;

import org.example.Spec.InstrumentSpec;

public abstract class Instrument {
    //it has few properties
    private String serialNumber;
    private double price;

    private InstrumentSpec instrumentSpec;

    public Instrument(String serialNumber, double price) {
        this.serialNumber = serialNumber;
        this.price = price;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public InstrumentSpec getSpec() {
        return instrumentSpec;
    }
}
