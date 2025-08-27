package com.web.weather.service.impl;

import com.web.weather.model.dto.request.AuthDto;
import com.web.weather.model.entity.User;
import com.web.weather.repository.SessionRepository;
import com.web.weather.repository.UserRepository;
import com.web.weather.service.UserService;
import com.web.weather.service.otherSevice.CookiesService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final CookiesService cookiesService;
    private final SessionRepository sessionRepository;

    @Override
    public void save(AuthDto authDto) {
        User user = convertToUser(authDto);
        String hashPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        user.setPassword(hashPassword);
        userRepository.save(user);
    }

    private User convertToUser (AuthDto authDto) {
        return new User(
                null,
                authDto.login(),
                authDto.password(),
                null,
                null
        );
    }

    public User getUserFromCook(HttpServletRequest request){
        Long userId = cookiesService.getUserIdFromCook(request);
        return  userRepository.findById(userId).orElseThrow();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    public void logout(HttpServletRequest request, HttpServletResponse response) {
        String sessionId = cookiesService.getSessionId(request);
        cookiesService.clearCookie(response, "sessionIdCook");
        sessionRepository.deleteById(sessionId);
    }
}
