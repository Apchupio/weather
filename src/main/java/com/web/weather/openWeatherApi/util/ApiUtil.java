package com.web.weather.openWeatherApi.util;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Paths;

@Component
public class ApiUtil {

    private String apiKey;

    @Value("${api.key.path}")
    private String  path;

    @Value("${name.file}")
    private String nameFile;

    @PostConstruct
    public void init() throws Exception {
        String filePath = Paths.get(path, nameFile).toString();
        apiKey = new String(Files.readAllBytes(Paths.get(filePath)));
    }

    public String getApiKey() {
        return apiKey;
    }
}
