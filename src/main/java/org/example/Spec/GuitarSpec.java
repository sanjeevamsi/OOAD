package org.example.Spec;

import org.example.enums.Builder;
import org.example.enums.Type;
import org.example.enums.Wood;

public class GuitarSpec extends InstrumentSpec {

    //Guitar spec extends from InstrumentSpec
    private int numString;

    public GuitarSpec(Builder builder, String model, Type type, Wood backWood, Wood topWood, int numString) {
        super(builder,model,type,backWood,topWood);
        this.numString = numString;
    }

    public int getNumString() {
        return numString;
    }

    public void setNumString(int numString) {
        this.numString = numString;
    }

    public boolean matches(GuitarSpec searchGuitarSpec) {
        if (builder != searchGuitarSpec.getBuilder()) {
            return false;
        }
        String model = searchGuitarSpec.getModel().toLowerCase();
        if ((model != null) && (!model.equals("")) &&
                (!model.equals(model.toLowerCase()))){
            return false;
        }
        if (searchGuitarSpec.getType() != type) {
            return false;
        }
        if (searchGuitarSpec.getBackWood() != backWood) {
            return false;
        }
        if (searchGuitarSpec.getTopWood() != topWood) {
            return false;
        }

        if(searchGuitarSpec.getNumString() != searchGuitarSpec.getNumString()) {
            return false;
        }
    }

}
