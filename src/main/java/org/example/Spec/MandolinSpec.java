package org.example.Spec;

import org.example.enums.Builder;
import org.example.enums.Style;
import org.example.enums.Type;
import org.example.enums.Wood;

public class MandolinSpec extends InstrumentSpec{

    private Style style;

    public MandolinSpec(Builder builder, String model, Type type, Wood backWood, Wood topWood, Style style) {
        super(builder,model,type,backWood,topWood);
        this.style = style;
    }

    //it has its own thing called getStyle
    public Style getStyle() {
        return style;
    }

    public boolean matches(GuitarSpec searchGuitarSpec) {
        if (getBuilder() != searchGuitarSpec.getBuilder()) {
            return false;
        }
        String model = searchGuitarSpec.getModel().toLowerCase();
        if ((model != null) && (!model.equals("")) &&
                (!model.equals(model.toLowerCase()))){
            return false;
        }
        if (searchGuitarSpec.getType() != getType()) {
            return false;
        }
        if (searchGuitarSpec.getBackWood() != getBackWood()) {
            return false;
        }
        if (searchGuitarSpec.getTopWood() != getTopWood()) {
            return false;
        }

        return true;
    }
}
