package com.web.weather.service.otherSevice;

import com.web.weather.exception.IncorrectUserDataException;
import com.web.weather.exception.PasswordNotMatchException;
import com.web.weather.exception.UserAlreadyExistException;
import com.web.weather.model.dto.request.AuthDto;
import com.web.weather.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SingUpService {

    private final UserRepository userRepository;

    public boolean userAlreadyExist(@Valid AuthDto authDto) {
        if (userRepository.existsByLogin(authDto.login())) {
            Map<String, String> fields = getFields(authDto);
            throw new UserAlreadyExistException(fields);
        } else {
            return true;
        }
    }

    public boolean incorrectData(AuthDto authDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = bindingResult.getFieldErrors().stream()
                    .collect(Collectors.toMap(
                            FieldError::getField,
                            FieldError::getDefaultMessage,
                            (existing, replacement) -> existing
                    ));
            Map<String, String> fields = getFields(authDto);
            throw new IncorrectUserDataException(fields, errors);
        }
        return true;
    }

    public boolean checkPasswords(AuthDto authDto) {
        if (authDto.password().equals(authDto.repeatPassword())){
            return true;
        } else {
            Map<String, String> fields = getFields(authDto);
            throw new PasswordNotMatchException(fields);
        }
    }

    private Map<String, String> getFields(AuthDto authDto) {
        return Map.of(
                "login", authDto.login(),
                "password", authDto.password()
        );
    }


}
