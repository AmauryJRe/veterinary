package com.clinic.vet.model.Taxonomy.Animalia.Chordata.Mammalia.Felidae.Pantherinae;

import java.util.Arrays;
import java.util.List;

public class CommonSickness {
    private static final List<String> felidaeSickness = Arrays.asList("tick-borne parasites", " systemic amyloidosis", "viral feline illnesses", "obesity", "dental disease");
    private static final List<String> felidaeTreatment = Arrays.asList("vaccine for feline panleukopenia (FPV)", "vaccine for feline calicivirus (FCV)", "vaccine for feline herpesvirus (FHV)",
            "heartworm preventives", "flea preventives", "tick preventives");

    public static List<String> CommonSickness(String family){
        return felidaeSickness;
    }

    public static List<String> CommonTreatment(String family) {
        return felidaeTreatment;
    }
}
