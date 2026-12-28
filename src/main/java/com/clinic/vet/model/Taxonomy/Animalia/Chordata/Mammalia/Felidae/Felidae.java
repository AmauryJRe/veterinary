package com.clinic.vet.model.Taxonomy.Animalia.Chordata.Mammalia.Felidae;

import com.clinic.vet.model.Taxonomy.Animalia.Chordata.Chordata;
import com.clinic.vet.model.Taxonomy.Animalia.Chordata.GeneralAttributes;

public interface Felidae extends Chordata {
    String Order = GeneralAttributes.Order.Carnivora.name();
    String Suborder = GeneralAttributes.SubOrder.Feliformia.name();
    String Family = GeneralAttributes.Family.Felidae.name();
}
