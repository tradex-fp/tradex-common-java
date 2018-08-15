package com.techx.tradex.common.utils;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techx.tradex.common.model.kafka.Message;
import com.techx.tradex.common.model.requests.DataRequest;

public class UserUtils {
	public static Long getUserId(ObjectMapper objectMapper, Message message){
    	try {
			DataRequest dataRequest = message.getData(objectMapper, DataRequest.class);
			return dataRequest.getHeaders().getToken().getUserId();
		} catch (IOException e) {
			e.printStackTrace();
		}
        return null;
    }
}
