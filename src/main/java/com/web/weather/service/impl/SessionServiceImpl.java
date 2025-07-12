package com.web.weather.service.impl;

import com.web.weather.model.entity.Session;
import com.web.weather.model.entity.User;
import com.web.weather.repository.SessionRepository;
import com.web.weather.repository.UserRepository;
import com.web.weather.service.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements SessionService {

    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;
    @Override
    public String createSession(User user) {
        Session session = new Session();
        UUID uuid = UUID.randomUUID();
        User userFromDb = userRepository.findByLogin(user.getLogin()).orElseThrow();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiresAt = now.plusMonths(1);
        session.setId(uuid.toString());
        session.setUser(userFromDb);
        session.setExpiresAt(expiresAt);
        sessionRepository.save(session);
        return session.getId();
    }
}
