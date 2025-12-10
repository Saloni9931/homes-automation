package com.qapitol.jsw.apitest.apis.impl;
import io.restassured.response.Response;


import com.qapitol.sauron.api.client.ApiClientFactory;
import com.qapitol.sauron.api.providers.LoginService;
import com.qapitol.sauron.common.configuration.Config;

import java.util.Map;
import java.util.UUID;

public class Loginimpl implements LoginService {

    @Override
    public Map<String, String> login() {
        return Map.of();
    }

    @Override
    public Map<String, String> login(ApiClientFactory apiClientFactory) {
        String rdashUrl = Config.getConfigProperty("baseurl");

        if(rdashUrl.equalsIgnoreCase(apiClientFactory.getAddress())){
            String ACCESS_TOKEN = "Authorization";
            return Map.of(ACCESS_TOKEN, Config.getConfigProperty("authToken"));
        }


        return Map.of();
    }
}




