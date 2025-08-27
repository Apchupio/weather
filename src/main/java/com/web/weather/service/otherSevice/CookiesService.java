package com.web.weather.service.otherSevice;

import com.web.weather.model.dto.request.AuthDto;
import com.web.weather.model.entity.Session;
import com.web.weather.repository.SessionRepository;
import com.web.weather.repository.UserRepository;
import com.web.weather.service.impl.SessionServiceImpl;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CookiesService {

    private final SessionRepository sessionRepository;
    private final UserRepository userRepository;
    private final SessionServiceImpl sessionService;

    public Long getUserIdFromCook(HttpServletRequest request) {
        String sessionId = getSessionId(request);

        if (sessionId == null) {
            return null;
        }

        return sessionRepository.findById(sessionId)
                .map(session -> session.getUser().getId())
                .orElse(null);
    }

    public String getSessionId(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return null;
        }
        return Arrays.stream(cookies)
                .filter(c -> "sessionIdCook".equals(c.getName()))
                .map(Cookie::getValue)
                .findFirst()
                .orElse(null);
    }

    public void clearCookie( HttpServletResponse response, String cookieName) {
        Cookie cookie = new Cookie(cookieName, null);
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);
    }

    public void addCookie(HttpServletResponse response, AuthDto authDto){
        String sessionId = sessionService.createSession(authDto);
        Cookie cookie = new Cookie("sessionIdCook", sessionId);
        cookie.setPath("/");
        cookie.setMaxAge(100000);
        response.addCookie(cookie);
    }
}

