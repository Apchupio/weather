package com.web.weather.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, length = 30)
    private String login;

    @Column(length = 40)
    private String password;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "user")
    private List<Locations> locations;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "user")
    private List<Session> sessions;

    public void addSession(Session session) {
        sessions.add(session);
    }

    public void addLocation(Locations location) {
        locations.add(location);
    }

    public void deleteSession(Session session) {

    }

    public void deleteLocation(Locations location){
        locations.remove(location);
    }
}
