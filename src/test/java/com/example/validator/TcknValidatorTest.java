package com.example.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TcknValidatorTest {

    @Test
    @DisplayName("Girdi boş string olduğunda false dönmelidir")
    void validateTckn_ShouldReturnFalse_WhenTcknIsEmptyString() {
        assertFalse(TcknValidator.validateTckn(""));
    }

    @Test
    @DisplayName("Girdi null olduğunda false dönmelidir")
    void validateTckn_ShouldReturnFalse_WhenTcknIsNull() {
        assertFalse(TcknValidator.validateTckn(null));
    }

    @Test
    @DisplayName("Girdi eksik haneli (10 basamaklı) olduğunda false dönmelidir")
    void validateTckn_ShouldReturnFalse_WhenTcknIsTenDigits() {
        assertFalse(TcknValidator.validateTckn("1234567890"));
    }

    @Test
    @DisplayName("Girdi fazla haneli (12 basamaklı) olduğunda false dönmelidir")
    void validateTckn_ShouldReturnFalse_WhenTcknIsTwelveDigits() {
        assertFalse(TcknValidator.validateTckn("123456789012"));
    }

    @Test
    @DisplayName("Girdi harf içerdiğinde false dönmelidir")
    void validateTckn_ShouldReturnFalse_WhenTcknContainsLetters() {
        assertFalse(TcknValidator.validateTckn("12O45ABC901"));
    }

    @Test
    @DisplayName("Girdi sıfır ile başladığında false dönmelidir")
    void validateTckn_ShouldReturnFalse_WhenTcknStartsWithZero() {
        assertFalse(TcknValidator.validateTckn("01234567890"));
    }

    @Test
    @DisplayName("Matematiksel algoritması hatalı olan TCKN için false dönmelidir")
    void validateTckn_ShouldReturnFalse_WhenTcknChecksumIsInvalid() {
        assertFalse(TcknValidator.validateTckn("12345678901"));
    }

    @Test
    @DisplayName("Geçerli 11 haneli TCKN girildiğinde true dönmelidir")
    void validateTckn_ShouldReturnTrue_WhenTcknIsValid() {
        assertTrue(TcknValidator.validateTckn("10000000146"));
    }
}