package com.web.weather.service.impl;

import com.web.weather.model.entity.User;
import com.web.weather.repository.UserRepository;
import com.web.weather.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void save(User user) {
        userRepository.save(user);
    }
}
