package com.suapi.suapiinterface;

import com.suapi.suapiclientsdk.client.SuapiClient;
import com.suapi.suapiclientsdk.model.User;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SuapiInterfaceApplicationTests {

    @Resource
    private SuapiClient suapiClient;

    @Test
    void contextLoads() {

    }

}
