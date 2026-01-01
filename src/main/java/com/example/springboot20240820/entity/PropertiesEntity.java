
package com.example.springboot_study_02.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/*
 * 定义配置文件里面的数据 entity
 * @ConfigurationProperties(prefix = "mayikt")
 *
 * ※@ConfigurationProperties　只读取.xml的文件，不读取.properties的文件
 * */
@ConfigurationProperties(prefix = "mayikt")
@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PropertiesEntity {
    private String userName;
    private Integer age;
    private String address;
}
