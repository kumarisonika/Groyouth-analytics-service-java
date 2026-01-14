package com.analytics_service.analytics_service.service;

import com.analytics_service.analytics_service.event.JobAppliedEvent;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class JobAnalyticsConsumer {
    private final StringRedisTemplate redis;

    public JobAnalyticsConsumer(StringRedisTemplate redis){
        this.redis= redis;
    }

    @KafkaListener(topics = "job-applied", groupId = "analytics-service")
    public void consume(JobAppliedEvent event){
        redis.opsForValue().increment("job:" + event.jobId + ":applications");
        System.out.println("Update analytics for job " + event.jobId);
    }
}
