package com.techx.tradex.common.model.notification;

import lombok.Data;

@Data
public class SocketClusterData {
    private String method;
    private Object payload;
}
