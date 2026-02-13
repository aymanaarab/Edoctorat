package com.rh.edoctorat_backend.services;

import com.rh.edoctorat_backend.models.Config;
import com.rh.edoctorat_backend.repositories.ConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConfigService {
    @Autowired
    private ConfigRepository configRepository;

    public Config getConfig() {
        return configRepository.findFirstByOrderByIdAsc(); // Assuming you have a single row of config
    }
}
