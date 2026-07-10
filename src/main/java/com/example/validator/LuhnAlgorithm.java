package com.example.validator;

import java.util.regex.Pattern;

public final class LuhnAlgorithm {

    private static final Pattern DIGIT_PATTERN = Pattern.compile("^\\d+$");

    private LuhnAlgorithm() {
        throw new IllegalStateException("Utility class cannot be instantiated");
    }

    public static boolean isValid(final String cardNumber) {
        if (cardNumber == null || !DIGIT_PATTERN.matcher(cardNumber).matches()) {
            return false;
        }

        int sum = 0;
        boolean alternate = false;

        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int n = cardNumber.charAt(i) - '0';

            if (alternate) {
                n *= 2;
                if (n > 9) {
                    n = (n % 10) + 1;
                }
            }
            sum += n;
            alternate = !alternate;
        }
        return (sum % 10 == 0);
    }
}