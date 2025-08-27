package com.web.weather.controller;

import com.web.weather.exception.IncorrectUserDataException;
import com.web.weather.exception.PasswordNotMatchException;
import com.web.weather.exception.SignInException;
import com.web.weather.exception.UserAlreadyExistException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(SignInException.class)
    public String userNotExist(Model model, SignInException exception) {
        model.addAttribute("login", exception.getField("login"));
        model.addAttribute("password", exception.getField("password"));
        model.addAttribute("message", exception.getMessage());
        return "signIn";
    }

    @ExceptionHandler(UserAlreadyExistException.class)
    public String userAlreadyExist(Model model, UserAlreadyExistException exception) {
        model.addAttribute("login", exception.getField("login"));
        model.addAttribute("password", exception.getField("password"));
        model.addAttribute("message", exception.getMessage());
        return "signUp";
    }

    @ExceptionHandler(IncorrectUserDataException.class)
    public String incorrectUserData(Model model, IncorrectUserDataException exception) {
        model.addAttribute("login", exception.getField("login"));
        model.addAttribute("password", exception.getField("password"));
        model.addAttribute("loginMessage", exception.getMessage("login"));
        model.addAttribute("passwordMessage", exception.getMessage("password"));
        return "signUp";
    }

    @ExceptionHandler(PasswordNotMatchException.class)
    public String passwordNotMatch(Model model, PasswordNotMatchException exception) {
        model.addAttribute("login", exception.getField("login"));
        model.addAttribute("password", exception.getField("password"));
        model.addAttribute("message", exception.getMessage());
        return "signUp";
    }
}
