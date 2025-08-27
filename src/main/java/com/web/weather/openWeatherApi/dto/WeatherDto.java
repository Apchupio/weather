package com.web.weather.openWeatherApi.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.web.weather.openWeatherApi.dto.weather.Main;
import com.web.weather.openWeatherApi.dto.weather.Sys;
import com.web.weather.openWeatherApi.dto.weather.Weather;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherDto {

    private Long locationId;

    @JsonProperty("sys")
    private Sys sys;

    @JsonProperty("name")
    private String locationName;

    @JsonProperty("main")
    private Main main;

    @JsonProperty("weather")
    private List<Weather> weather;

}
