package com.techx.tradex.common.exceptions;

import java.util.List;

import com.techx.tradex.common.constants.ErrorCodeEnums;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneralException extends RuntimeException {
    private String code = ErrorCodeEnums.INTERNAL_SERVER_ERROR.name();
    private List<String> messageParams;
    private Throwable source;

    public GeneralException(String code, List<String> messageParams) {
        this.code = code;
        this.messageParams = messageParams;
    }

    public String getMessage() {
        return this.code;
    }

    public GeneralException source(Throwable source) {
        this.source = source;
        return this;
    }



    public synchronized Throwable getCause() {
        return this.source;
    }
}
