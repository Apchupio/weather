package com.web.weather.service.otherSevice;

import com.web.weather.exception.SignInException;
import com.web.weather.model.entity.Session;
import com.web.weather.model.entity.User;
import com.web.weather.repository.SessionRepository;
import com.web.weather.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SignInService {

    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;

    public boolean exists(User user) {
        if (userRepository.existsByLogin(user.getLogin())) {
            return true;
        } else {
            Map<String, String> fields = Map.of(
                    "login", user.getLogin(),
                    "password", user.getPassword()
            );
            throw new SignInException(fields);
        }
    }
}
