package com.web.weather.controller;

import com.web.weather.exception.SignInException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(SignInException.class)
    public String userNotExist(Model model, SignInException exception) {
        model.addAttribute("fields", exception.getFields());
        model.addAttribute("message", exception.getMessage());
        return "/auth";
    }
}
