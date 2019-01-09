package com.techx.tradex.common.model.requests;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Token {
    protected String domain;
    protected String userId;
    protected String serviceCode;
    protected String connectionId;
    protected String serviceId;
    protected String serviceName;
    protected int clientId;
    protected int serviceUserId;
    protected int loginMethod;
    protected int refreshTokenId;
    protected int[] scopeGroupIds;
    protected String serviceUsername;
    protected UserData userData;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public class UserData {
        protected String username;
        protected String[] orderKeys;
        protected String identifierNumber;
        protected String branchCode;
        protected String mngDeptCode;
        protected String deptCode;
        protected String agencyNumber;
    }
}
