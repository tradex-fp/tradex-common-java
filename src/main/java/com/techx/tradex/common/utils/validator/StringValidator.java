package com.techx.tradex.common.utils.validator;

import com.techx.tradex.common.constants.ErrorCodeEnums;
import com.techx.tradex.common.utils.DefaultUtils;
import com.techx.tradex.common.utils.StringUtils;
import lombok.Data;

import java.text.ParseException;

@Data
public class StringValidator extends Validator<String> {
    public static IValidator<String> DATE_FORMAT_CHECK = (s) -> {
        try {
            return DefaultUtils.DATE_FORMAT.parse(s);
        } catch (ParseException e) {
            return null;
        }
    };
    private boolean empty = false;
    private Object defaultValueIfEmpty;
    private IValidator<String> format;
    private IValidator<String> value;

    public StringValidator(String fieldName, String fieldValue) {
        super(fieldName, fieldValue);
    }

    public StringValidator empty(Object defaultValue) {
        this.defaultValueIfEmpty = defaultValue;
        return this.empty();
    }

    public StringValidator empty() {
        this.empty = true;
        return this;
    }

    public StringValidator format(IValidator validate) {
        this.format = validate;
        return this;
    }

    public StringValidator value(IValidator validate) {
        this.value = validate;
        return this;
    }

    private boolean passedEmpty() {
        return this.empty || !StringUtils.isEmpty(this.fieldValue);
    }

    protected Object doCheck() {
        Object result = 0;
        if (this.empty && StringUtils.isEmpty(this.fieldValue)) {
            this.addError(ErrorCodeEnums.EMPTY_VALUE.name(), this.fieldName);
            return null;
        }
        if (this.format != null && this.passedEmpty()) {
            result = this.format.valid(this.fieldValue);
            if (result == null) {
                this.addError(ErrorCodeEnums.INVALID_FORMAT.name(), this.fieldName);
                return null;
            }
        }
        if (this.value != null && this.passedEmpty()) {
            result = this.value.valid(this.fieldValue);
            if (result == null) {
                this.addError(ErrorCodeEnums.INVALID_VALUE.name(), this.fieldName, this.fieldName, this.fieldValue);
                return null;
            }
        }
        return result;
    }
}
