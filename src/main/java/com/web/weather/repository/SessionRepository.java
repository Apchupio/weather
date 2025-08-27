package com.web.weather.repository;

import com.web.weather.model.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SessionRepository extends JpaRepository<Session, String> {

    Optional<Session> findById(String id);

    @Override
    void deleteById(String s);
}
