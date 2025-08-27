package com.web.weather.repository;

import com.web.weather.model.entity.Locations;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;

public interface LocationsRepository extends JpaRepository<Locations, Long> {

    @Override
    void deleteById(Long locationId);
}
