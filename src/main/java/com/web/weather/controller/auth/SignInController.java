package com.web.weather.controller.auth;

import com.web.weather.model.dto.request.AuthDto;
import com.web.weather.repository.UserRepository;
import com.web.weather.service.impl.SessionServiceImpl;
import com.web.weather.service.otherSevice.CookiesService;
import com.web.weather.service.otherSevice.SignInService;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/weather/sign-in")
public class SignInController {

    private final SignInService signInService;
    private final CookiesService cookiesService;

    @GetMapping("/page")
    public String signInPage() {
        return "signIn";
    }

    @GetMapping("/auth")
    public String signIn(@ModelAttribute AuthDto authDto, HttpServletResponse response) {
        signInService.exists(authDto);
        cookiesService.addCookie(response, authDto);
        return "redirect:/weather";
    }
}
