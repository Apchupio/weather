package com.web.weather.service;

import com.web.weather.model.dto.request.AuthDto;
import com.web.weather.model.entity.User;

public interface UserService {
    void save (AuthDto authDto);
}
