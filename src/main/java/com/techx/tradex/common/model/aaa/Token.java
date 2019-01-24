package com.techx.tradex.common.model.aaa;

import com.techx.tradex.common.model.kafka.BaseAfterLoginRequest;
import lombok.Data;

import java.util.List;

@Data
public class Token {
    private String domain;
    private Long userId;
    private String serviceCode;
    private ConnectionId connectionId;
    private String serviceId;
    private String serviceName;
    private Long clientId;
    private Long serviceUserId;
    private Long loginMethod;
    private Long refreshTokenId;
    private Long[] scopeGroupIds;
    private String serviceUsername;
    private UserData userData;

    @Data
    public static class UserData {
        private String username;
        private List<String> orderKeys;
        private String identifierNumber;
        private String branchCode;
        private String mngDeptCode;
        private String deptCode;
        private String agencyNumber;
    }

    @Data
    public static class ConnectionId extends BaseAfterLoginRequest.ConnectionId {
    }
}
