package com.example.validator;

import java.util.regex.Pattern;

public final class TcknAlgorithm {

    private static final Pattern TCKN_PATTERN = Pattern.compile("^\\d{11}$");
    private static final String ZERO_PREFIX = "0";

    private TcknAlgorithm() {
        throw new IllegalStateException("Utility class cannot be instantiated");
    }

    public static boolean isValid(final String tcKimlikNo) {
        if (tcKimlikNo == null || !TCKN_PATTERN.matcher(tcKimlikNo).matches()) {
            return false;
        }

        if (tcKimlikNo.startsWith(ZERO_PREFIX)) {
            return false;
        }

        final int[] haneler = new int[11];
        for (int i = 0; i < 11; i++) {
            haneler[i] = tcKimlikNo.charAt(i) - '0';
        }

        final int teklerToplami = haneler[0] + haneler[2] + haneler[4] + haneler[6] + haneler[8];
        final int ciftlerToplami = haneler[1] + haneler[3] + haneler[5] + haneler[7];

        int beklenen10Hane = ((teklerToplami * 7) - ciftlerToplami) % 10;
        if (beklenen10Hane < 0) {
            beklenen10Hane += 10;
        }

        if (haneler[9] != beklenen10Hane) {
            return false;
        }

        int ilk10Toplam = 0;
        for (int i = 0; i < 10; i++) {
            ilk10Toplam += haneler[i];
        }

        return haneler[10] == (ilk10Toplam % 10);
    }
}