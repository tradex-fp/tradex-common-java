package com.techx.tradex.common.model.responses;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Status {
    private String code;
    private List<String> messageParams;
    private List<Error> errors = new ArrayList<>();

    public Status(String code, List<String> messageParams) {
        this.code = code;
        this.messageParams = messageParams;
    }

    public Status add(Error error) {
        this.errors.add(error);
        return this;
    }
}
