package com.web.weather.service.impl;

import com.web.weather.model.entity.Locations;
import com.web.weather.model.entity.User;
import com.web.weather.openWeatherApi.dto.LocationDto;
import com.web.weather.repository.LocationsRepository;
import com.web.weather.repository.UserRepository;
import com.web.weather.service.LocationService;
import com.web.weather.service.otherSevice.CookiesService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {

    private final LocationsRepository locationsRepository;
    private final UserRepository userRepository;
    private final UserServiceImpl userService;
    @Override
    public void addLocation(LocationDto location, HttpServletRequest request) {
        User user = userService.getUserFromCook(request);
        Locations locations = Locations.builder()
                .id(null)
                .name(location.getName())
                .user(user)
                .longitude(location.getLongitude())
                .latitude(location.getLatitude())
                .build();
        locationsRepository.save(locations);
        user.addLocation(locations);
        userRepository.save(user);
    }

    @Override
    public void deleteLocation(Long locationId, HttpServletRequest request) {
        User user = userService.getUserFromCook(request);
        Locations location = locationsRepository.findById(locationId).orElseThrow();
        user.deleteLocation(location);
        locationsRepository.deleteById(locationId);
    }

}
