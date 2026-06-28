package com.fahad.library.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
        .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login").permitAll()

                .requestMatchers("/books/delete/**",
                                 "/members/delete/**")
                .hasRole("ADMIN")

                .anyRequest()
                .authenticated()
        )
            .formLogin(form -> form

                    .loginPage("/login")

                    .defaultSuccessUrl("/", true)

                    .permitAll()
            )

            .logout(logout -> logout

                    .logoutSuccessUrl("/login?logout")

                    .permitAll()
            );

        return http.build();
    }

    @Bean
    InMemoryUserDetailsManager users() {

        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("admin123")
                .roles("ADMIN")
                .build();

        UserDetails librarian = User.withDefaultPasswordEncoder()
                .username("librarian")
                .password("lib123")
                .roles("LIBRARIAN")
                .build();

        return new InMemoryUserDetailsManager(admin, librarian);
    }    
}