package com.web.weather.service.otherSevice;

import com.web.weather.exception.SignInException;
import com.web.weather.model.dto.request.AuthDto;
import com.web.weather.repository.SessionRepository;
import com.web.weather.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;


@Service
@RequiredArgsConstructor
public class SignInService {

    private final UserRepository userRepository;

    public boolean exists(AuthDto authDto) {
        if (userRepository.existsByLogin(authDto.login())) {
            return true;
        } else {
            Map<String, String> fields = Map.of(
                    "login", authDto.login(),
                    "password", authDto.password()
            );
            throw new SignInException(fields);
        }
    }
}
