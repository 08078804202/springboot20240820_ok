package com.example.springboot20240820.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigProperties {
    @Bean
    @ConfigurationProperties(prefix = "third-party-item")
    public ThirdPartyItem thirdPartyItem(){
        return new ThirdPartyItem();
    }
}
