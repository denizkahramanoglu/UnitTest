package com.example.validator;

import java.util.logging.Logger;

public class InsuranceTransformationService {

    private static final Logger logger = Logger.getLogger(InsuranceTransformationService.class.getName());

    private final TcknValidator tcknValidator;
    private final LuhnValidator luhnValidator;

    // Tipler farklı: Biri TcknValidator, diğeri LuhnValidator
    public InsuranceTransformationService(TcknValidator tcknValidator, LuhnValidator luhnValidator) {
        this.tcknValidator = tcknValidator;
        this.luhnValidator = luhnValidator;
    }

    public void process(final String tckn, final String creditCardNumber) {
        if (!tcknValidator.validateTckn(tckn)) {
            throw new IllegalArgumentException("Hata: TCKN doğrulaması başarısız!");
        }

        if (!luhnValidator.validateCard(creditCardNumber)) {
            throw new IllegalArgumentException("Hata: Kredi kartı doğrulaması başarısız!");
        }

        // İsteğin üzerine log mesajı sadeleştirildi
        logger.info("Başarılı.");
    }
}