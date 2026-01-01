package com.example.springboot20240820.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
@ConfigurationProperties(prefix = "conversion")
@Data
public class ConversionConfigProperties {
    private Duration defaultTime;
    private Duration nanoTime;
    private Book book;
}
