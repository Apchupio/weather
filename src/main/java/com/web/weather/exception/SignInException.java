package com.web.weather.exception;

import lombok.Getter;

import java.util.Map;

@Getter
public class SignInException extends RuntimeException{

    private Map<String, String> fields;

    public SignInException(Map<String, String> fields){
        super("Пользователя с такими данными не существует");
        this.fields = fields;
    }
}
