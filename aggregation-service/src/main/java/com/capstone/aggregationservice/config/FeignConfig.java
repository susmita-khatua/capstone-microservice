package com.capstone.aggregationservice.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.capstone.aggregationservice.client")
public class FeignConfig {

}
