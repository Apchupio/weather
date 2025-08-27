package com.web.weather.controller;

import com.web.weather.model.entity.User;
import com.web.weather.openWeatherApi.dto.WeatherDto;
import com.web.weather.openWeatherApi.services.OpenWeatherService;
import com.web.weather.service.impl.LocationServiceImpl;
import com.web.weather.service.impl.UserServiceImpl;
import com.web.weather.service.otherSevice.CookiesService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/weather")
public class IndexPageController {

    private final CookiesService cookiesService;
    private final UserServiceImpl userService;
    private final OpenWeatherService openWeatherService;
    private final LocationServiceImpl locationService;

    @GetMapping
    public String mainPage(HttpServletRequest request, Model model) {
        Long userId = cookiesService.getUserIdFromCook(request);
        if (userId != null) {
            User user = userService.getUserById(userId);
            List<WeatherDto> weathers = openWeatherService.getWeather(user.getLocations());
            model.addAttribute("user", user);
            model.addAttribute("weathers", weathers);
            return "index";
        } else {
            return "redirect:/weather/sign-in/page";
        }
    }

    @PostMapping("/log-out/id")
    public String logout(HttpServletRequest request, HttpServletResponse response) {
        userService.logout(request, response);
        return "redirect:/weather/sign-in/page";
    }

    @PostMapping("/delete/location/id")
    public String deleteLocation(@RequestParam(name = "locationId") Long locationId, HttpServletRequest request) {
        System.out.println(locationId);
        locationService.deleteLocation(locationId, request);
        return "redirect:/weather";
    }

}
