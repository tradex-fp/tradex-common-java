package com.techx.tradex.common.model;

import com.techx.tradex.common.model.aaa.Token;
import lombok.Data;

@Data
public class TokenExtendData {
    protected Long[] sgIds;
    protected Token.ConnectionId conId;
    protected String sc;
    protected String su;
    protected Token.UserData ud;
}
