package com.auth_service.client;

import com.auth_service.fallbackHandler.ConfigServiceFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "config-service"
,fallback = ConfigServiceFallback.class)

public interface ConfigServiceClient {

    @GetMapping("/config/testMsg")
    public  String getConfigMsg();
}
