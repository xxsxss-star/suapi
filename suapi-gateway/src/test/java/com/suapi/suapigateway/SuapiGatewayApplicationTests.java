package com.suapi.suapigateway;

import com.suapi.suapicommon.model.constant.CommonConstant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.data.redis.core.ZSetOperations;

import java.util.Set;

@SpringBootTest
class SuapiGatewayApplicationTests {

    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    void contextLoads() {
        ZSetOperations<String,Object> zSetOperations = redisTemplate.opsForZSet();
//        try {
//            zSetOperations.add(CommonConstant.NONCE_KEY, "12345", System.currentTimeMillis() / 1000);
//            zSetOperations.add(CommonConstant.NONCE_KEY, "12346", System.currentTimeMillis() / 1000);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        zSetOperations.remove(CommonConstant.NONCE_KEY, "12345");
//        zSetOperations.remove(CommonConstant.NONCE_KEY, "12346");
//        Double score = redisTemplate.opsForZSet().score(CommonConstant.NONCE_KEY, "12345");
//        System.out.println(score);

//        ZSetOperations<String, Object> zSetOps = redisTemplate.opsForZSet();
//
//        // 获取所有元素及其分数（升序）
//        Set<ZSetOperations.TypedTuple<Object>> tuples = zSetOps.rangeWithScores(CommonConstant.NONCE_KEY, 0, -1);
//
//        if (tuples != null) {
//            for (ZSetOperations.TypedTuple<Object> tuple : tuples) {
//                Object value = tuple.getValue();   // 元素值
//                Double score = tuple.getScore();   // 分数
//                System.out.println("Value: " + value + ", Score: " + score);
//            }
//        }

    }

}
