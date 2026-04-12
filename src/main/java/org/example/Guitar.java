package org.example;

import org.example.Spec.GuitarSpec;

public class Guitar extends Instrument {

    private GuitarSpec spec;

    public Guitar(String serialNumber, double price, GuitarSpec spec) {
        super(serialNumber, price);
        this.spec = spec;
    }

    public GuitarSpec getSpec() {
        return this.spec;
    }

}
