package com.example.validator;

import java.util.logging.Logger;

public class InsuranceTransformationService {

    private static final Logger logger = Logger.getLogger(InsuranceTransformationService.class.getName());

    private final ValidatorStrategy tcknValidator;
    private final ValidatorStrategy luhnValidator;


    public InsuranceTransformationService(ValidatorStrategy tcknValidator, ValidatorStrategy luhnValidator) {
        this.tcknValidator = tcknValidator;
        this.luhnValidator = luhnValidator;
    }

    public void processPolicyCreation(final String tckn, final String creditCardNumber) {
        if (!tcknValidator.validate(tckn)) {
            throw new IllegalArgumentException("Hata: TCKN doğrulaması başarısız!");
        }

        if (!luhnValidator.validate(creditCardNumber)) {
            throw new IllegalArgumentException("Hata: Kredi kartı doğrulaması başarısız!");
        }

        logger.info("TCKN ve Kredi kartı Doğrulaması Doğrudur.");
    }
}