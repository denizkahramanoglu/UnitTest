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
    private TcknValidator tcknValidator;

    @Mock
    private LuhnValidator luhnValidator;

    @InjectMocks
    private InsuranceTransformationService service;

    @Test
    void shouldProcessSuccessfullyWhenBothInputsAreValid() {
        when(tcknValidator.validateTckn(anyString())).thenReturn(true);
        when(luhnValidator.validateCard(anyString())).thenReturn(true);

        assertDoesNotThrow(() -> service.process("12345678901", "4000123456789010"));
    }

    @Test
    void shouldThrowExceptionWhenTcknIsInvalid() {
        when(tcknValidator.validateTckn(anyString())).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.process("111", "4000123456789010"));

        assertEquals("Hata: TCKN doğrulaması başarısız!", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenCardIsInvalid() {
        when(tcknValidator.validateTckn(anyString())).thenReturn(true);
        when(luhnValidator.validateCard(anyString())).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.process("12345678901", "9999"));

        assertEquals("Hata: Kredi kartı doğrulaması başarısız!", exception.getMessage());
    }
}