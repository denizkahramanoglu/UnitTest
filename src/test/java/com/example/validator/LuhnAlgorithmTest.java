package com.example.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LuhnAlgorithmTest {

    @Test
    @DisplayName("Girdi boş string olduğunda true dönmelidir")
    void isValid_ShouldReturnTrue_WhenCardNumberIsEmptyString() {
        assertTrue(LuhnAlgorithm.isValid(""));
    }

    @Test
    @DisplayName("Girdi tek basamaklı '0' olduğunda true dönmelidir")
    void isValid_ShouldReturnTrue_WhenCardNumberIsSingleDigitZero() {
        assertTrue(LuhnAlgorithm.isValid("0"));
    }

    @Test
    @DisplayName("Geçerli 11 haneli kart numarasında true dönmelidir")
    void isValid_ShouldReturnTrue_WhenElevenDigitCardNumberIsValid() {
        assertTrue(LuhnAlgorithm.isValid("79927398713"));
    }

    @Test
    @DisplayName("Geçerli 16 haneli kart numarasında true dönmelidir")
    void isValid_ShouldReturnTrue_WhenSixteenDigitCardNumberIsValid() {
        assertTrue(LuhnAlgorithm.isValid("49927398716"));
    }
    @Test
    @DisplayName("Girdi tek basamaklı '1' olduğunda false dönmelidir")
    void isValid_ShouldReturnFalse_WhenCardNumberIsSingleDigitOne() {
        assertFalse(LuhnAlgorithm.isValid("1"));
    }

    @Test
    @DisplayName("Girdi tek basamaklı '9' olduğunda false dönmelidir")
    void isValid_ShouldReturnFalse_WhenCardNumberIsSingleDigitNine() {
        assertFalse(LuhnAlgorithm.isValid("9"));
    }

    @Test
    @DisplayName("Matematiksel toplamı hatalı olan kart numarasında false dönmelidir")
    void isValid_ShouldReturnFalse_WhenCardNumberIsInvalid() {
        assertFalse(LuhnAlgorithm.isValid("79927398714"));
    }
    @Test
    @DisplayName("Girdi null olduğunda NullPointerException fırlatmalıdır")
    void isValid_ShouldThrowNullPointerException_WhenCardNumberIsNull() {
        assertThrows(NullPointerException.class, () -> {
            LuhnAlgorithm.isValid(null);
        });
    }

    @Test
    @DisplayName("Girdi harf içerdiğinde NumberFormatException fırlatmalıdır")
    void isValid_ShouldThrowNumberFormatException_WhenCardNumberContainsLetters() {
        assertThrows(NumberFormatException.class, () -> {
            LuhnAlgorithm.isValid("7992a7398713");
        });
    }

    @Test
    @DisplayName("Girdi boşluk içerdiğinde NumberFormatException fırlatmalıdır")
    void isValid_ShouldThrowNumberFormatException_WhenCardNumberContainsSpaces() {
        assertThrows(NumberFormatException.class, () -> {
            LuhnAlgorithm.isValid("7992 7398");
        });
    }

    @Test
    @DisplayName("Girdi tire içerdiğinde NumberFormatException fırlatmalıdır")
    void isValid_ShouldThrowNumberFormatException_WhenCardNumberContainsDashes() {
        assertThrows(NumberFormatException.class, () -> {
            LuhnAlgorithm.isValid("7992-7398");
        });
    }
}