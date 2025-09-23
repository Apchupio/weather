package com.web.weather.service;

import com.web.weather.model.dto.AuthDto;

public interface SessionService {

    String createSession(AuthDto authDto);

    void sessionClean();
}
