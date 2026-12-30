
package com.example.leavemanagement.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@Configuration
public class DatabaseConfig {

    @Bean
    @Primary
    public DataSource dataSource(
            @Value("${DATABASE_URL}") String databaseUrl) {

        if (databaseUrl == null || databaseUrl.isBlank()) {
            throw new IllegalStateException("DATABASE_URL is missing");
        }

        String normalized = databaseUrl.trim();

        if (normalized.startsWith("postgresql://")) {
            normalized = "jdbc:" + normalized;
        } else if (normalized.startsWith("postgres://")) {
            normalized = "jdbc:postgresql://" +
                    normalized.substring("postgres://".length());
        }

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(normalized);
        config.setDriverClassName("org.postgresql.Driver");
        config.setMaximumPoolSize(5);

        return new HikariDataSource(config);
    }
}
