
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

        URI uri = URI.create(databaseUrl);

        String[] credentials = uri.getRawUserInfo().split(":", 2);

        String username = URLDecoder.decode(
                credentials[0], StandardCharsets.UTF_8);

        String password = URLDecoder.decode(
                credentials[1], StandardCharsets.UTF_8);

        String database = uri.getPath().substring(1);

        String jdbcUrl = "jdbc:postgresql://"
                + uri.getHost()
                + ":" + uri.getPort()
                + "/" + database;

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
