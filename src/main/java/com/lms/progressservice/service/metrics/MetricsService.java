package com.lms.progressservice.service.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MetricsService {
    private final MeterRegistry registry;

    @Bean(name = "counterPassAssessment")
    public Counter counterPassAssessment(){
        return Counter.builder("assessments.passed.total")
                .description("Total assessments passed")
                .register(registry);
    }

    @Bean(name = "counterContentComplete")
    public Counter counterContentComplete(){
        return Counter.builder("content.completed.total")
                .description("Total content completed")
                .register(registry);
    }

    @Bean(name = "counterProgressComplete")
    Counter counterProgressComplete(){
        return Counter.builder("progress.completed.total")
                .description("Total progress complete")
                .register(registry);
    }
}
