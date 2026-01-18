package ait._1.shop.security.security_config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * @author Sergey Bugaenko
 * {@code @date} 11.09.2025
 */

/*
1. Получение всех продуктов - всем пользователям, включая анонимных (не прошли аутентификацию)
2. Получение продукта по id - аутентифицированным пользователям с любой ролью (залогинен)
3. Сохранение продукта в БД - только администраторам (пользователя с ролью ADMIN)
 */



@Configuration
@EnableWebSecurity // все входящие http запросы будут проверяться Security
@EnableMethodSecurity // Позволяет защитить отдельные методы
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .httpBasic(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/files").permitAll()
                        .requestMatchers(HttpMethod.GET, "/products").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/products/{id}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/products/{id}").authenticated()
                        .requestMatchers(HttpMethod.POST, "/products").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/products/{id}").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/customers").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/customers").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.PUT, "/customers/{customerId}/add-product/{productId}")
                        .hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.GET, "/customers/{id}/average-price")
                        .hasAnyRole("ADMIN", "USER")

                        .requestMatchers(HttpMethod.GET, "/hello").permitAll()

                        .requestMatchers(HttpMethod.POST, "/register").permitAll()

                );
        return http.build();
    }


}
