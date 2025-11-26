package com.arlan.eitau.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.arlan.eitau.service.UsuarioDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UsuarioDetailsService userDetailsService;

    @Autowired
    private CustomAuthSuccessHandler successHandler;

    @Bean
    PasswordEncoder  passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.authorizeRequests()
        	.antMatchers("/login", "/css/**", "/js/**").permitAll()
        	.antMatchers("/usuarios/**").hasRole("ADMIN")
        	.antMatchers("/area-cliente/**").hasAnyRole("ADMIN", "CLIENTE")
        	.anyRequest().authenticated()
        	.and()
        	.formLogin()
        	.loginPage("/login")       
        	.successHandler(successHandler) 
        	.permitAll()
        	.and()
        	.logout()
        	.logoutUrl("/logout")
        	.logoutSuccessUrl("/login?logout")
        	.permitAll();

        return http.build();
    }

    @Bean
    public AuthenticationManager authManager(HttpSecurity http) throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
        		.userDetailsService(userDetailsService)
        		.passwordEncoder(passwordEncoder())
        		.and()
        		.build();
    }

}
