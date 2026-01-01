package com.example.springboot20240820.config;

import com.example.springboot20240820.entity.MailCrendential;
import lombok.Data;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.util.List;
import java.util.Map;

//https://blog.csdn.net/weixin_45747084/article/details/135179305
@Configuration
@ConfigurationProperties(prefix = "mail")
@Data
@Validated
public class MailConfigProperties {
        @NotBlank
        private String hostName;
        @Max(6475)
        @Min(1048)
        private int port;
        @Pattern(regexp = "^[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,6}$")
        private String from;

        private List<String> recipients;
        private Map<String, String> headers;
        private MailCrendential mailCrendential;
}
