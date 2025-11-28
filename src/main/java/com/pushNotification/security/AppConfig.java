package com.pushNotification.security;


import com.pushNotification.service.JWTService;
import com.pushNotification.service.TokenBlockListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class AppConfig {

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private JWTAuthFIlter jwtAuthFilter;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private TokenBlockListService tokenBlockListService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(customUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()) // Disable CSRF protection (only for testing APIs, not in production)
                .headers(
                        headers -> headers
                                .frameOptions(frameOptions -> frameOptions.deny())
                ) // ⬅️ sets X-Frame-Options: DENY)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/home/welcome",
                                "/home/contact",
                                "/home/about",
                                "/auth/register",
                                "/auth/login"
                        ) // Publicly accessed
                        .permitAll()
                        .requestMatchers("/user/**").hasRole("USER") // 🔐 Only ROLE_USER
                        .anyRequest()
                        .authenticated()// 🔒 all other pages
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .logout(logout -> {
                    logout
                            .logoutUrl("auth/logout")
                            .logoutSuccessHandler((request, response, authentication) -> {
                                String header = request.getHeader("Authorization");
                                if (header != null && header.startsWith("Bearer ")) {
                                    String token = header.replace("Bearer ", "").trim();
                                    tokenBlockListService.blockToken(token); // invalidate JWT
                                }
                                response.sendRedirect("/home/welcome"); // redirect to base page
                            })
                            .permitAll();
                }).httpBasic(Customizer.withDefaults());// Enable Basic Authentication (used in Postman)

        return http.build();
    }
}
