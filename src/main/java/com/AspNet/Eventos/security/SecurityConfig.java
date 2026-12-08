package com.AspNet.Eventos.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {
    @SuppressWarnings ("deprecation")
    @Bean 
    public PasswordEncoder passwordEncoder(){
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean 
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(auth-> auth
            .requestMatchers("/css/**","/js/**","/images/**","/login")
            .permitAll().anyRequest().authenticated()
        )
        .formLogin(form-> form
            .loginPage("/login")
            .loginProcessingUrl("/login")
            .defaultSuccessUrl("/",true)
            .usernameParameter("login")
            .passwordParameter("pass")
            .permitAll()
        )
        .logout(logout-> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login?logout")
            .permitAll()
        );
        return http.build();
    }
}
