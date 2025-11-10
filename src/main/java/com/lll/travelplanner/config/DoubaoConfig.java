package com.lll.travelplanner.config;

import com.volcengine.ark.runtime.service.ArkService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
        return new ArkService(apiKey);
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getEndpointId() {
        return endpointId;
    }
}
