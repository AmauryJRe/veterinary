package com.clinic.vet.advice;


public class PetNotFoundException extends  RuntimeException {
    public PetNotFoundException(Long id){
        super("Little furry not found "+id);
    }
}
