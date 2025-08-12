package com.suapi.project.service.impl;

import com.suapi.project.service.UserInterfaceInfoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserInterfaceInfoServiceImplTest {

    @Autowired
    private UserInterfaceInfoService userInterfaceInfoService;

    @Test
    public void invokeCount() {
//        boolean b = userInterfaceInfoService.invokeCount(1L, 3L);
//        Assertions.assertTrue(b);
    }
}