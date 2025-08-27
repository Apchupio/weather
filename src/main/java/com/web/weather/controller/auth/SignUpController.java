package com.web.weather.controller.auth;

import com.web.weather.model.dto.request.AuthDto;
import com.web.weather.service.UserService;
import com.web.weather.service.impl.UserServiceImpl;
import com.web.weather.service.otherSevice.SingUpService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/weather/sign-up")
public class SignUpController {

    private final SingUpService singUpService;
    private final UserServiceImpl userService;

    @GetMapping("/page")
    public String signInPage(){
        return "signUp";
    }

    @PostMapping("/auth")
    public String createUser(@Valid AuthDto authDto, BindingResult bindingResult) {
        if (singUpService.userAlreadyExist(authDto) &&
                singUpService.incorrectData(authDto, bindingResult) &&
                singUpService.checkPasswords(authDto)) {
            userService.save(authDto);
            return "redirect:/weather/sign-in/page";
        }
        return "redirect:/error/page";
    }
}
