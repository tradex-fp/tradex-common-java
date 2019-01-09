package com.techx.tradex.common.model.requests;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DataRequest {
    protected Headers headers;
    protected String sourceIp;
    protected String deviceType;
}
