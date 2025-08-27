package com.web.weather.openWeatherApi.services;

import com.web.weather.model.entity.Locations;
import com.web.weather.openWeatherApi.dto.LocationDto;
import com.web.weather.openWeatherApi.dto.WeatherDto;
import com.web.weather.openWeatherApi.util.ApiUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OpenWeatherService {

    @Autowired
    private final ApiUtil apiUtil;
    private final RestTemplate restTemplate;
    private String API_KEY;
    private final String URL_GET_LOCATIONS = "https://api.openweathermap.org/geo/1.0/direct?q=%s&limit=%d&appid=%s";
    private final String URL_GET_WEATHER =    "https://api.openweathermap.org/data/2.5/weather?lat=%s&lon=%s&appid=%s";

    @Autowired
    public OpenWeatherService(ApiUtil apiUtil, RestTemplate restTemplate) {
        this.apiUtil = apiUtil;
        this.restTemplate = restTemplate;
        this.API_KEY = apiUtil.getApiKey();
    }

    public List<LocationDto> getLocations (String cityName) {
        String fullUrl = String.format(URL_GET_LOCATIONS, cityName, 5, API_KEY);

        ResponseEntity<List<LocationDto>> locations = restTemplate.exchange(
                fullUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<LocationDto>>() {
                }
        );
        return locations.getBody();

    }

    private WeatherDto getWeatherByCoordinates(BigDecimal longitude, BigDecimal latitude) {
        String fullUrl = String.format(URL_GET_WEATHER, latitude, longitude, API_KEY);
        return restTemplate.getForEntity(fullUrl, WeatherDto.class).getBody();
    }

    public List<WeatherDto> getWeather(List<Locations> locations) {
        if (locations.isEmpty()) {
            return null;
        } else {
            return locations.stream()
                    .map(location -> {
                        WeatherDto weather = getWeatherByCoordinates(location.getLongitude(), location.getLatitude());
                        weather.setLocationId(location.getId());
                        return weather;
                    })
                    .collect(Collectors.toList());
        }
    }


}
