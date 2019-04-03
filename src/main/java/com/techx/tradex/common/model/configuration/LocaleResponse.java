package com.techx.tradex.common.model.configuration;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class LocaleResponse extends ArrayList<LocaleResponse.LocaleItem> {

    @Data
    public static class File {
        private String namespace;
        private String url;
    }

    @Data
    public static class LocaleItem {
        private List<File> files;
        private String lang;
        private String latestVersion;
        private String msName;
    }
}
