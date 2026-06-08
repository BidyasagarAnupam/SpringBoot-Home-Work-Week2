package com.example.bidyasagar.module2HomeWork.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeNumberValidator implements ConstraintValidator<PrimeNumberValidation, Integer> {
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        for(int i=2; i<value; i++) {
            if(value % i == 0) return false;
        }
        return true;
    }
}
