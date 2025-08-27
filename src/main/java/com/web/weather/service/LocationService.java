package com.web.weather.service;

import com.web.weather.model.entity.Locations;
import com.web.weather.openWeatherApi.dto.LocationDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface LocationService {

    void addLocation(LocationDto location, HttpServletRequest request);
    void deleteLocation(Long locationId, HttpServletRequest request);
}
