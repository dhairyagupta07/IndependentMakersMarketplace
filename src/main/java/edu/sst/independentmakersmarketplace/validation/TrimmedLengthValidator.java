package edu.sst.independentmakersmarketplace.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TrimmedLengthValidator
        implements ConstraintValidator<TrimmedLength, CharSequence> {

    private int min;
    private int max;

    @Override
    public void initialize(TrimmedLength annotation) {
        this.min = annotation.min();
        this.max = annotation.max();
    }

    @Override
    public boolean isValid(
            CharSequence value,
            ConstraintValidatorContext context
    ) {
        if (value == null) {
            return true;
        }

        int length = value.toString().trim().length();

        return length >= min && length <= max;
    }
}