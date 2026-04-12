package org.example;

import org.example.Spec.GuitarSpec;
import org.example.Spec.MandolinSpec;

public class Mandolin extends Instrument{

    private MandolinSpec spec;

    public Mandolin(String serialNumber, double price, MandolinSpec spec) {
        super(serialNumber, price);
        this.spec = spec;
    }

    public MandolinSpec getSpec() {
        return spec;
    }
}
