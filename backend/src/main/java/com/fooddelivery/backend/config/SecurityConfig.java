
package com.fooddelivery.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.fooddelivery.backend.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter,
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder
    ) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.userDetailsService = userDetailsService;
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration
    ) throws Exception {

        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )

            .exceptionHandling(exception ->
                exception.authenticationEntryPoint(
                    new HttpStatusEntryPoint(
                        HttpStatus.UNAUTHORIZED
                    )
                )
            )

            .authenticationProvider(authenticationProvider())

            .authorizeHttpRequests(authorize ->
                authorize

                    .requestMatchers("/api/auth/**")
                    .permitAll()

                    .requestMatchers("/uploads/**")
                    .permitAll()

                    .requestMatchers("/error")
                    .permitAll()

                    .requestMatchers(
                        HttpMethod.GET,
                        "/api/restaurants/*/menu-items/**"
                    )
                    .hasAnyRole(
                        "CUSTOMER",
                        "RESTAURANT",
                        "DRIVER",
                        "ADMIN"
                    )

                    .requestMatchers(
                        HttpMethod.POST,
                        "/api/restaurants/*/menu-items/**"
                    )
                    .hasAnyRole("RESTAURANT", "ADMIN")

                    .requestMatchers(
                        HttpMethod.PUT,
                        "/api/restaurants/*/menu-items/**"
                    )
                    .hasAnyRole("RESTAURANT", "ADMIN")

                    .requestMatchers(
                        HttpMethod.DELETE,
                        "/api/restaurants/*/menu-items/**"
                    )
                    .hasAnyRole("RESTAURANT", "ADMIN")

                    .requestMatchers(
                        HttpMethod.POST,
                        "/api/restaurants"
                    )
                    .hasRole("RESTAURANT")

                    .requestMatchers(
                        HttpMethod.PATCH,
                        "/api/orders/*/assign-driver/*"
                    )
                    .hasAnyRole("RESTAURANT", "ADMIN")

                    .requestMatchers("/api/drivers/**")
                    .hasRole("DRIVER")

                    .anyRequest()
                    .authenticated()
            )

            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
