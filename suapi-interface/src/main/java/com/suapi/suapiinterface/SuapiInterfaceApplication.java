package com.suapi.suapiinterface;

import com.suapi.suapiclientsdk.SuApiClientConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableConfigurationProperties(SuApiClientConfig.class)
//@ComponentScan({"com.suapi"})
public class SuapiInterfaceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SuapiInterfaceApplication.class, args);
    }

}
