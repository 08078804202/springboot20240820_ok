package com.example.springboot20240820;

import com.example.springboot20240820.config.ConfigProperties;
import com.example.springboot20240820.config.ConversionConfigProperties;
import com.example.springboot20240820.config.MailConfigProperties;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MydemoApplicationTests {
    @Autowired
    private MailConfigProperties mailConfigProperties;


    @Autowired
    private ConfigProperties configProperties;

    @Autowired
    private ConversionConfigProperties conversionConfigProperties;

    @Test
   void testMailConfigProperties(){
        System.out.println(mailConfigProperties);
    }

    @Test
    void testConfigProperties(){
        System.out.println(configProperties);
    }

    @Test
    void testConfigurationProperties(){
        System.out.println(conversionConfigProperties);
    }
}
