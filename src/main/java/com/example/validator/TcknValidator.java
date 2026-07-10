package com.example.validator;

public class TcknValidator {

    public static boolean validateTckn(String tcKimlikNo) {
        // 1. 11 hane kontrolü ve boşluk/harf kontrolü
        if (tcKimlikNo == null || !tcKimlikNo.matches("\\d{11}")) {
            return false;
        }

        // 2. İlk rakam 0 olamaz
        if (tcKimlikNo.startsWith("0")) {
            return false;
        }

        int[] haneler = new int[11];
        for (int i = 0; i < 11; i++) {
            haneler[i] = Character.getNumericValue(tcKimlikNo.charAt(i));
        }

        // 3. 10. Hane Algoritması: (1, 3, 5, 7, 9. basamaklar toplamı * 7) - (2, 4, 6, 8. basamaklar toplamı)
        int teklerToplami = haneler[0] + haneler[2] + haneler[4] + haneler[6] + haneler[8];
        int ciftlerToplami = haneler[1] + haneler[3] + haneler[5] + haneler[7];

        int beklenen10Hane = ((teklerToplami * 7) - ciftlerToplami) % 10;
        if (beklenen10Hane < 0) {
            beklenen10Hane += 10;
        }

        if (haneler[9] != beklenen10Hane) {
            return false;
        }

        // 4. 11. Hane Algoritması: İlk 10 basamağın toplamından elde edilen mod 10
        int ilk10Toplam = 0;
        for (int i = 0; i < 10; i++) {
            ilk10Toplam += haneler[i];
        }

        int beklenen11Hane = ilk10Toplam % 10;

        return haneler[10] == beklenen11Hane;
    }
}
