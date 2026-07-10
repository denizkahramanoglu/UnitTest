package com.example.validator;

public class TcknValidator implements ValidatorStrategy {
    @Override
    public boolean validate(final String input) {
        return TcknAlgorithm.isValid(input);
    }
}