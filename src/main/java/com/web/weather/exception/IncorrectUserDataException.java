package com.web.weather.exception;

import lombok.Getter;

import java.util.Map;

@Getter
public class IncorrectUserDataException extends RuntimeException {
    private final Map<String, String> fields;
    private final Map<String, String> errors;

    public IncorrectUserDataException(Map<String, String> fields, Map<String, String> errors){
        this.fields = fields;
        this.errors = errors;
    }

    public String getField(String nameField) {
        return fields.get(nameField);
    }

    public String getMessage(String object) {
        return  errors.get(object);
    }
}
