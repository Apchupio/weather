package com.web.weather.openWeatherApi.dto.weather;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Main {

    @JsonProperty("temp")
    private double temperature;

    @JsonProperty("humidity")
    private int humidity;

    @JsonProperty("feels_like")
    private double feelsLike;

    public int getFeelsLike() {
        return (int) Math.round(feelsLike - 273.15);
    }

    public int getTemperature() {
        return (int) Math.round(temperature - 273.15);
    }
}
