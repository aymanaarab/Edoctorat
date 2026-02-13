package com.rh.edoctorat_backend.controllers;

import com.rh.edoctorat_backend.models.Config;
import com.rh.edoctorat_backend.services.ConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ConfigController {
    @Autowired
    private ConfigService configService;

    @GetMapping("/get-base-config/")
    public Config getBaseConfig() {
        return configService.getConfig();
    }
}
