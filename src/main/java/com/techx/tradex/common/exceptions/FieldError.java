package com.techx.tradex.common.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FieldError {
    private String code;
    private String param;
    private List<String> messageParams;
}
