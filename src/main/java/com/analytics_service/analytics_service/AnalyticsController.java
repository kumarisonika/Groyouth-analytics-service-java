package com.analytics_service.analytics_service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final StringRedisTemplate redis;

    public AnalyticsController(StringRedisTemplate redis){
        this.redis= redis;
    }

    @GetMapping("/job/{id}")
    public String jobStats(@PathVariable Long id){
        return redis.opsForValue().get("job:"+id+":applications");
    }
}
