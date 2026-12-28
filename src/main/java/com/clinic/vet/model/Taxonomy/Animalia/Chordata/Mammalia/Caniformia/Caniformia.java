package com.clinic.vet.model.Taxonomy.Animalia.Chordata.Mammalia.Caniformia;

import com.clinic.vet.model.Taxonomy.Animalia.Chordata.Chordata;
import com.clinic.vet.model.Taxonomy.Animalia.Chordata.GeneralAttributes;

public interface Caniformia extends Chordata {
    String Order = GeneralAttributes.Order.Carnivora.name();
    String Suborder = GeneralAttributes.SubOrder.Caniformia.name();
    final String Family = GeneralAttributes.Family.Canidae.name();
}
