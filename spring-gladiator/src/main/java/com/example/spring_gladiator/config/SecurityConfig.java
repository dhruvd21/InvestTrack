package com.example.spring_gladiator.config;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .authorizeHttpRequests(auth -> auth 

               // here i am adding the filterchain for swagger
                .requestMatchers(
                        "/swagger-ui/**",
                        "/v3/api-docs/**").permitAll()
                

                // Public endpoints
                .requestMatchers("/api/login", "/api/register").permitAll()
                
                .requestMatchers(HttpMethod.POST, "/api/investments/**").hasRole("Admin")
                .requestMatchers(HttpMethod.PUT,  "/api/investments/**").hasRole("Admin")
                .requestMatchers(HttpMethod.GET,  "/api/investments/**").hasAnyRole("Admin", "User")

                .requestMatchers(HttpMethod.POST, "/api/inquiries").hasRole("User")
                .requestMatchers(HttpMethod.GET, "/api/inquiries").hasRole("Admin")
                .requestMatchers(HttpMethod.GET, "/api/inquiries/user/**").hasRole("User")
                .requestMatchers(HttpMethod.DELETE, "/api/inquiries/**").hasRole("Admin")
                .requestMatchers(HttpMethod.PUT,  "/api/inquiries/**").hasRole("Admin")


                .requestMatchers(HttpMethod.POST, "/api/feedback").hasAnyRole("User")
                .requestMatchers(HttpMethod.GET, "/api/feedback").hasRole("Admin")
                .requestMatchers(HttpMethod.GET, "/api/feedback/user/**").hasRole("User")
                .requestMatchers(HttpMethod.DELETE, "/api/feedback/**").hasRole("User")
               
                .anyRequest().authenticated()
            )
            .exceptionHandling(ex -> ex.authenticationEntryPoint(jwtAuthenticationEntryPoint))
            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of(
            "https://8081-fffbabefdbfbfbcbbbbabfefedcebeddbadd.premiumproject.examly.io"
        ));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setExposedHeaders(List.of("Authorization")); // important for frontend access to token
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
