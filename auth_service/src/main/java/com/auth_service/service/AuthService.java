package com.auth_service.service;

import com.auth_service.client.ConfigServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    ConfigServiceClient configServiceClient;

    public  String getConfigMsg(){
        return  configServiceClient.getConfigMsg();
    }
}
