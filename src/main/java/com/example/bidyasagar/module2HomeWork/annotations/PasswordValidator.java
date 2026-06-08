package com.example.bidyasagar.module2HomeWork.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<PasswordValidation, String> {
    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        return isContainLowerCase(password) &&
                isContainUpperCase(password) &&
                isContainSpecialCharacter(password) &&
                isLengthMinimum10(password);
    }

    private boolean isContainUpperCase(String password) {
        return password.matches(".*[A-Z].*");
    }

    private boolean isContainLowerCase(String password) {
        return password.matches(".*[a-z].*");
    }

    private boolean isContainSpecialCharacter(String password) {
        return password.matches(".*[^a-zA-Z0-9].*");
    }

    private boolean isLengthMinimum10(String password) {
        return password.length() >= 10;
    }
}
