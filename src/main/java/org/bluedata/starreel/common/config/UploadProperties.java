package org.bluedata.starreel.common.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "storage.local")
@Getter
@Setter
public class UploadProperties {

    private String root;

    private String videoFolder;

    private String coverFolder;

}