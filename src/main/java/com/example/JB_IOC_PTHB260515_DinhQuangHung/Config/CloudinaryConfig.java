package com.example.JB_IOC_PTHB260515_DinhQuangHung.Config;

import com.cloudinary.Cloudinary;
import lombok.Value;
import org.springframework.beans.factory.support.ManagedProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfig {
    @Value("${cloudinary.cloud_name}")
    private String cloudName;

    @Value("${cloudinary.api_key}")
    private String api_key;

    @Value("${cloudinary.api_secret}")
    private String apiSecret;

    @Bean
    public Cloudinary cloudinary() {
        Map<String,String> config=new HashMap<>();
        config.put("cloud_name",cloudName);
        config.put("api_key",api_key);
        config.put("api_secret",apiSecret);
        return new Cloudinary(config);
    }

}
