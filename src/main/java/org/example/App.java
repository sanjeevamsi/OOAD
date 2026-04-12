package org.example;

import org.example.Spec.GuitarSpec;
import org.example.enums.Builder;
import org.example.enums.Type;
import org.example.enums.Wood;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        GuitarSpec spec = new GuitarSpec(Builder.FINDER,"2026",Type.ACOUSTIC, Wood.INDIAN_ROSEWOOD, Wood.BRAZILIAN_ROSEWOOD);

        Guitar g = new Guitar("xyz", 15000,spec);

        Builder b = g.getSpec().getBuilder();
        System.out.println(b);
    }
}
