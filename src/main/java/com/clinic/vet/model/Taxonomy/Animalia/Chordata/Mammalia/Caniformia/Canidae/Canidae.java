package com.clinic.vet.model.Taxonomy.Animalia.Chordata.Mammalia.Caniformia.Canidae;

import  com.clinic.vet.model.Taxonomy.Animalia.Chordata.GeneralAttributes;
import com.clinic.vet.model.Taxonomy.Animalia.Chordata.Mammalia.Caniformia.Caniformia;

public interface Canidae extends Caniformia {
    String SubFamily = GeneralAttributes.Subfamily.Canidae.name();
    String Genus = Subattributes.Genus.Canis.name();
    String Species = "";
}
