package org.example.reto4spring2.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de seguridad para la versión MVC.
 *
 * En esta versión se desactiva la autenticación HTTP Basic
 * y se permite el acceso a todas las rutas, ya que el control
 * de sesión se realiza manualmente con HttpSession.
 */
@Configuration
public class SecurityConfig {

    /**
     * Configura la seguridad de la aplicación para el modo MVC.
     *
     * @param http objeto HttpSecurity
     * @return cadena de filtros de seguridad
     * @throws Exception si ocurre un error
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/logout", "/css/**", "/js/**", "/images/**").permitAll()
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form.disable())
                .httpBasic(httpBasic -> httpBasic.disable());

        return http.build();
    }
}