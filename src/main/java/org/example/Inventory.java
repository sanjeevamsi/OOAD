package org.example;

import org.example.Spec.GuitarSpec;
import org.example.Spec.InstrumentSpec;
import org.example.Spec.MandolinSpec;
import org.example.enums.Builder;
import org.example.enums.Style;
import org.example.enums.Type;
import org.example.enums.Wood;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Inventory {

    //list of Guitars
    List<Guitar> guitars;
    List<Mandolin> mandolins;

    List<Instrument> instruments;

    //when inventory is created so the guitars
    public Inventory() {
//        guitars = new LinkedList<>();
//        mandolins = new LinkedList<>();
        instruments = new LinkedList<>();
    }

    //adding guitar
    public void addGuitar(String serialNumber, double price,
                          Builder builder, String model,Type type, Wood backWood, Wood topWood, int numString) {

        GuitarSpec spec = new GuitarSpec(builder,model,type,backWood,topWood, numString);

        Guitar guitar = new Guitar(serialNumber, price,spec);
        instruments.add(guitar);
    }

    //adding mandolin
    public void addMandolin(String serialNumber, double price,
                          Builder builder, String model,Type type, Wood backWood, Wood topWood, Style style) {

        MandolinSpec mandolinspec = new MandolinSpec(builder,model,type,backWood,topWood, style);

        Mandolin mandolin = new Mandolin(serialNumber, price,mandolinspec);
        instruments.add(mandolin);
    }
    //or else i can just create one addmethod
    public void addInstrument(String serialNumber, double price, InstrumentSpec spec) {
        //if the instrument spec has style then we need to add inside the
        Instrument instrument = null;
        if (spec instanceof GuitarSpec) {
            instrument = new Guitar(serialNumber,price,(GuitarSpec)spec);
        }else if(spec instanceof MandolinSpec) {
            instrument = new Mandolin(serialNumber, price, (MandolinSpec)spec);
        }
        instruments.add(instrument);
    }

    //lets get the instrument
    public Instrument getInstrument(String serialNumber) {
        //i have to loop throught instruments
        for(Instrument i : instruments) {
            if(i.getSerialNumber().equals(serialNumber)) {
                return i;
            }
        }
        //if nothing is present it shouldr return null
        return null;
    }

    //InstrumentSpec spec => Encapsulation
    //InstrumentSpec used by so many subclasses => Inheritance
    public List<Instrument> search(InstrumentSpec searchInstrument) {
        //lets a linked list or else list to add the matching guitar and return it.
        List<Instrument> matchingInstrument = new ArrayList<>();
        for (Instrument instrument : instruments) {
            //from list of guitar for every guitar we first fetch the guitarSpec of that
            //THIS IS POLYMORPHISM
            if(instrument.getSpec().equals(searchInstrument)) {
                matchingInstrument.add(instrument);
            }
        }
        return matchingInstrument;
    }
}
