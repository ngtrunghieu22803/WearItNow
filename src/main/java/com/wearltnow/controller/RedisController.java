package com.wearltnow.controller;

import com.wearltnow.service.base.BaseRedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/redis")
@RequiredArgsConstructor
public class RedisController {

    private final BaseRedisService<String, String, String> redisService;

    @PostMapping
    public String set(){
        redisService.set("key2", "value2");
        return "ok";
    }
}
