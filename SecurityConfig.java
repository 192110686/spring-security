package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.demo.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig{

    //passwrd enoder
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
     @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
        return config.getAuthenticationManager();
    }
    //authentication provider
    @Bean
    public AuthenticationProvider authenticationProvider(CustomUserDetailsService cds, PasswordEncoder encoder){
        DaoAuthenticationProvider p = new DaoAuthenticationProvider(cds);
        p.setPasswordEncoder(encoder);
        return p;
    }
    
    //security filter chain 
   @Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
    http
         .csrf(csrf -> csrf.disable())
         .authorizeHttpRequests(auth -> auth
            .requestMatchers(HttpMethod.POST, "/api/signup").permitAll() // Allow signup endpoint without authentication
            .requestMatchers("/api/").hasAnyRole("USER", "ADMIN")
            .requestMatchers("/api/admin").hasRole("ADMIN")
            .anyRequest().authenticated() // Other requests require authentication
         )
         .formLogin(form->form.permitAll())
         .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
    return http.build();
}

    //authenticationmanager
   
}