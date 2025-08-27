package com.web.weather.service.impl;

import com.web.weather.model.dto.request.AuthDto;
import com.web.weather.model.entity.Session;
import com.web.weather.model.entity.User;
import com.web.weather.repository.SessionRepository;
import com.web.weather.repository.UserRepository;
import com.web.weather.service.SessionService;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.DialectOverride;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements SessionService {

    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;

    @Override
    public String createSession(AuthDto authDto) {
        UUID uuid = UUID.randomUUID();
        User userFromDb = userRepository.findByLogin(authDto.login()).orElseThrow();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiresAt = now.plusMonths(1);
        Session session = Session.builder()
                .id(uuid.toString())
                .user(userFromDb)
                .expiresAt(expiresAt)
                .build();
        sessionRepository.save(session);
        userFromDb.addSession(session);
        userRepository.save(userFromDb);
        return session.getId();
    }

    @Override
    @Scheduled(fixedRate = 86400000)
    public void sessionClean() {
        List<Session> sessions = sessionRepository.findAll();
        LocalDateTime now = LocalDateTime.now();
        sessions.stream()
                .filter(session -> session.getExpiresAt().isBefore(now))
                .forEach(sessionRepository::delete);
    }
}
