package com.clinic.vet.model.Taxonomy.Animalia.Chordata.Mammalia.Felidae.Felinae;

import com.clinic.vet.model.Taxonomy.Taxonomy;

public class Caracal extends Taxonomy implements Felinae {
    /**
     * Options:
     *
     * @param option to choose between species <br>
     *               1: Caracal_aurata <br>
     *               2: Caracal_caracal
     */
    public Caracal(int option) {
        super(arguments(option));
    }

    private static String[] arguments(int option) {
        String[] parameters = new String[8];
        parameters[0] = Phylum;
        parameters[1] = Subclass;
        parameters[2] = Order;
        parameters[3] = Suborder;
        parameters[4] = Family;
        parameters[5] = SubFamily;
        String Genus = Subattributes.Genus.Caracal.name();
        parameters[6] = Genus;
        String Species = option == 1 ? Subattributes.Species.Caracal_aurata.name() : Subattributes.Species.Caracal_caracal.name();
        parameters[7] = Species;
        return parameters;
    }

}

