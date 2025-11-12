package com.lll.travelplanner.config;

import com.volcengine.ark.runtime.service.ArkService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 *
 * 豆包大语言模型配置
 */
@Configuration
public class DoubaoConfig {
    @Value("${doubao.ark.api-key}")
    private String apiKey;
    @Value("${doubao.ark.endpoint-id}")
    private String endpointId;
    @Bean
    public ArkService arkService() {
        return ArkService.builder()
                .apiKey(apiKey)
                .timeout(Duration.ofSeconds(500)) // 关键！
                .build(); // 关键！;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getEndpointId() {
        return endpointId;
    }
}
