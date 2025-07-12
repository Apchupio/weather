package com.web.weather.controller;

import com.web.weather.model.entity.Session;
import com.web.weather.model.entity.User;
import com.web.weather.service.SessionService;
import com.web.weather.service.impl.SessionServiceImpl;
import com.web.weather.service.otherSevice.SignInService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class SignInController {

    private final SignInService signInService;
    private final SessionServiceImpl sessionService;

    @GetMapping("weather/sign-in")
    public String signIn(@ModelAttribute User user, HttpServletResponse response) {
        signInService.exists(user);
        String sessionId = sessionService.createSession(user);
        Cookie cookie = new Cookie("sessionIdCook", sessionId);
        response.addCookie(cookie);
        return "redirect:/weather/main";
    }
}
