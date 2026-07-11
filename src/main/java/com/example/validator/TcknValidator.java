package com.example.validator;

public class TcknValidator {

    private TcknValidator() {
        throw new IllegalStateException("Utility class");
    }

    public static boolean validateTckn(String tcKimlikNo) {

        if (tcKimlikNo == null || !tcKimlikNo.matches("\\d{11}")) {
            return false;
        }


        if (tcKimlikNo.startsWith("0")) {
            return false;
        }

        int[] haneler = new int[11];
        for (int i = 0; i < 11; i++) {
            haneler[i] = Character.getNumericValue(tcKimlikNo.charAt(i));
        }


        int teklerToplami = haneler[0] + haneler[2] + haneler[4] + haneler[6] + haneler[8];
        int ciftlerToplami = haneler[1] + haneler[3] + haneler[5] + haneler[7];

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

        int beklenen11Hane = ilk10Toplam % 10;

        return haneler[10] == beklenen11Hane;
    }
}
