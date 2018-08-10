package com.techx.tradex.common.utils.validator;


import com.techx.tradex.common.exceptions.FieldError;
import com.techx.tradex.common.exceptions.InvalidParameterException;
import lombok.Data;
import rx.Observer;

import java.util.Arrays;
import java.util.List;

@Data
public abstract class Validator<T> {
    protected Validator checkIfPassed;
    protected InvalidParameterException exception;
    protected String fieldName;
    protected T fieldValue;
    protected boolean throwOnFail = true;
    protected Observer<?> observer;

    public Validator notThrowOnFail() {
        this.throwOnFail = false;
        return this;
    }

    public Validator(String fieldName, T fieldValue) {
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

    public void doThrow() {
        if (this.exception == null || this.exception.getErrors().isEmpty()) {
            return;
        }
        throw this.exception;
    }

    public Object addError(FieldError error) {
        this.exception.add(error);
        return null;
    }

    public Object addError(String code, String param) {
        this.exception.add(new FieldError(code, param));
        return null;
    }

    public Object addError(String code, String param, List<String> messageParams) {
        this.exception.add(new FieldError(code, param, messageParams));
        return null;
    }

    public Object addError(String code, String param, String... messageParams) {
        this.exception.add(new FieldError(code, param, Arrays.asList(messageParams)));
        return null;
    }

    public void dependOn(Validator other) {
        this.checkIfPassed = other;
    }

    public Object check() {
        this.exception = new InvalidParameterException();
        if (this.checkIfPassed != null && this.checkIfPassed.check() == null) {
            return null;
        }

        Object transformed = this.doCheck();
        if (this.throwOnFail) {
            this.doThrow();
        }
        return transformed;
    }

    protected abstract Object doCheck();
}
