package com.voshify.shared.web.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class ContactValidator implements ConstraintValidator<Contact, String> {

    private static final Pattern CONTACT_PATTERN =
            Pattern.compile("^(\\+\\d{1,3}[- ]?)?\\d{10}$");

    @Override
    public void initialize(Contact contact) {
    }

    @Override
    public boolean isValid(String s, ConstraintValidatorContext context) {
        if (s == null) {
            return true;
        }
        return CONTACT_PATTERN.matcher(s.trim()).matches();
    }
}