package com.nino.tattoo_booking;


import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    private final JdbcTemplate jdbc;

    public HealthController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/health")
    public Map<String,String> health() {
        Integer db = jdbc.queryForObject("select 1", Integer.class);
        return Map.of("status", "OK", "db", db == 1 ? "up" : "down");
    }
}
