package com.web.weather.exception;

import java.util.Map;

public class PasswordNotMatchException extends RuntimeException{

    private Map<String, String> fields;

    public PasswordNotMatchException(Map<String, String> fields) {
        super("Пароли не совпадают");
        this.fields = fields;
    }

    public String getField(String nameField) {
        return fields.get(nameField);
    }
}
