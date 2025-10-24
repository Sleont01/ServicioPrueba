/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas.Configuration;

import com.digis01.SLeonProgramacionNCapas.Component.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author digis
 */
@Configuration
public class SecurityConfig {
    
    private final JwtFilter jwtFilter;
    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
    {
        return http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                            .requestMatchers("/auth/**", "/login", "/error", "/css/**", "/js/**", "/images/**", "/usuarioapi/recover", "/usuarioapi/request")
                                    .permitAll()
                        
                            .requestMatchers(HttpMethod.DELETE, "/usuarioapi/**", "/direccionapi/**")
                                    .hasRole("Administrador")
                            .requestMatchers(HttpMethod.POST, "/usuarioapi/**", "/usuarioapi/cargamasiva", 
                                    "/usuarioapi/cargamasiva/procesar", "/direccionapi/**")
                                    .hasRole("Administrador")
                            .requestMatchers(HttpMethod.PUT, "/usuarioapi/**", "/direccionapi/**")
                                    .hasRole("Administrador")
                            .requestMatchers(HttpMethod.PATCH, "/usuarioapi/status/**")
                                    .hasRole("Administrador")
                        
                            .requestMatchers(HttpMethod.GET, "/usuarioapi", "/usuarioapi/**", "/usuarioapi/action/**", 
                                    "/rolapi/**", "/paisapi/**", "/municipioapi/**", "/municipioapi/repository/**",
                                    "/estadoapi/**", "/estadoapi/repository/**", "/direccionapi/repository/**", 
                                    "/coloniaapi/**","/coloniaapi/repository/**")
                                    .permitAll()
                        
                            .anyRequest().authenticated())
                
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    
     
    
}
