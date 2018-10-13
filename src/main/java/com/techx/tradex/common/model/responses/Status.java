package com.techx.tradex.common.model.responses;

import com.techx.tradex.common.model.kafka.DefaultPartitionBody;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Status implements DefaultPartitionBody {
    private String code;
    private List<String> messageParams;
    private List<Error> params = new ArrayList<>();

    public Status(String code, List<String> messageParams) {
        this.code = code;
        this.messageParams = messageParams;
    }

    public Status add(Error error) {
        this.params.add(error);
        return this;
    }
}
