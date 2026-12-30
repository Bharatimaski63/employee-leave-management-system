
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
            throw new IllegalStateException(
                    "DATABASE_URL is missing");
        }

        URI uri = URI.create(databaseUrl.trim());

        String userInfo = uri.getRawUserInfo();

        if (userInfo == null) {
            throw new IllegalStateException(
                    "Database URL has no username and password");
        }

        String[] credentials = userInfo.split(":", 2);

        if (credentials.length != 2) {
            throw new IllegalStateException(
                    "Invalid database credentials format");
        }

        String username = URLDecoder.decode(
                credentials[0], StandardCharsets.UTF_8);

        String password = URLDecoder.decode(
                credentials[1], StandardCharsets.UTF_8);

        String jdbcUrl = "jdbc:postgresql://"
                + uri.getHost()
                + ":" + uri.getPort()
                + uri.getRawPath();

        if (uri.getRawQuery() != null) {
            jdbcUrl += "?" + uri.getRawQuery();
        }

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(jdbcUrl);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName("org.postgresql.Driver");
        config.setMaximumPoolSize(5);

        return new HikariDataSource(config);
    }
}
