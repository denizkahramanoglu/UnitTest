package com.example.validator;

public class LuhnValidator implements ValidatorStrategy {
    @Override
    public boolean validate(final String input) {
        return LuhnAlgorithm.isValid(input);
    }
}