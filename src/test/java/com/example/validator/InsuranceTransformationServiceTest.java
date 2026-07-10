package com.example.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InsuranceTransformationServiceTest {

    @Mock
    private ValidatorStrategy tcknValidator;

    @Mock
    private ValidatorStrategy luhnValidator;

    @InjectMocks
    private InsuranceTransformationService service;

    @Test
    void shouldProcessSuccessfullyWhenBothInputsAreValid() {
        // Arrange
        when(tcknValidator.validate(anyString())).thenReturn(true);
        when(luhnValidator.validate(anyString())).thenReturn(true);

        // Act & Assert
        assertDoesNotThrow(() -> service.processPolicyCreation("12345678901", "4000123456789010"));
    }

    @Test
    void shouldThrowExceptionWhenTcknIsInvalid() {
        // Arrange
        when(tcknValidator.validate(anyString())).thenReturn(false);

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.processPolicyCreation("111", "4000123456789010"));

        // Assert
        assertEquals("Hata: TCKN doğrulaması başarısız!", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenCardIsInvalid() {
        // Arrange
        when(tcknValidator.validate(anyString())).thenReturn(true);
        when(luhnValidator.validate(anyString())).thenReturn(false);

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.processPolicyCreation("12345678901", "9999"));

        // Assert
        assertEquals("Hata: Kredi kartı doğrulaması başarısız!", exception.getMessage());
    }
}