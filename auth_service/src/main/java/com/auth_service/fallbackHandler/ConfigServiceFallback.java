package com.auth_service.fallbackHandler;

import com.auth_service.client.ConfigServiceClient;
import org.springframework.stereotype.Component;

@Component
public class ConfigServiceFallback implements ConfigServiceClient {
    @Override
    public String getConfigMsg() {
        return "Config service is down , please try after some time ";
    }
}
