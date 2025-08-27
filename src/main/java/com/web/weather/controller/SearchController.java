package com.web.weather.controller;

import com.web.weather.model.entity.User;
import com.web.weather.openWeatherApi.dto.LocationDto;
import com.web.weather.openWeatherApi.services.OpenWeatherService;
import com.web.weather.service.impl.LocationServiceImpl;
import com.web.weather.service.impl.UserServiceImpl;
import com.web.weather.service.otherSevice.CookiesService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/weather/search")
@RequiredArgsConstructor
public class SearchController {

    private final OpenWeatherService openWeatherService;
    private final LocationServiceImpl locationService;
    private final CookiesService cookiesService;
    private final UserServiceImpl userService;

    @GetMapping("/name")
    public String searchLocation(@RequestParam String name, Model model, HttpServletRequest request) {
        Long userId = cookiesService.getUserIdFromCook(request);
        if (userId != null) {
            List<LocationDto> locations = openWeatherService.getLocations(name);
            User user = userService.getUserById(userId);
            model.addAttribute("user", user);
            model.addAttribute("locations", locations);
            return "search";
        } else {
            return "redirect:/weather/sign-in/page";
        }
    }

    @PostMapping("/location/add")
    public String addLocation(@ModelAttribute LocationDto locationDto, HttpServletRequest request) {
        locationService.addLocation(locationDto, request);
        return "redirect:/weather";
    }
}
