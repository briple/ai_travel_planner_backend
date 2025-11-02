package com.lll.travelplanner.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties("aliyun")
@Component
public class AliProperties {
    private Profile profile;

    @Data
    public static class Profile {
        private String accessKeyId;
        private String accessKeySecret;
        private String regionId;
        private String sysDomain;
        private String sysVersion;
        private String templateCode;
        private String signName;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }
}
