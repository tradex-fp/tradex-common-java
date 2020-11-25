package com.techx.tradex.common.model.requests;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Headers {
    protected Token token;
    protected Token secToken;
    protected String acceptLanguage;
    protected String platform;
}
