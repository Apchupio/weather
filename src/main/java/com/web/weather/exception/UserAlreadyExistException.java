package com.web.weather.exception;

import lombok.Getter;

import java.util.Map;

@Getter
public class UserAlreadyExistException extends RuntimeException {

    private Map<String, String> fields;

    public UserAlreadyExistException(Map<String, String> fields) {
        super("Данный логин занят");
        this.fields = fields;
    }

    public String getField(String nameField) {
        return fields.get(nameField);
    }
}
