package com.example.FranLucuixProyectoIntegrado.security;

import com.example.FranLucuixProyectoIntegrado.services.JpaUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private JpaUserDetailsService userDetailsService;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Value("${frontend.url}")
    private String frontendUrl;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors().and()
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth

                                // Redsys
                                .requestMatchers(HttpMethod.POST, "/api/pagos/redsys/crear").hasAnyRole("CLIENTE", "ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/pagos/redsys/notificacion").permitAll()

// Productos
                                .requestMatchers(HttpMethod.GET, "/api/productos", "/api/productos/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/productos").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/productos/**").hasAnyRole("CLIENTE", "ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/productos/**").hasRole("ADMIN")

// Variaciones de producto
                                .requestMatchers(HttpMethod.GET, "/api/variaciones", "/api/variaciones/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/variaciones").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/variaciones/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/variaciones/**").hasRole("ADMIN")

// Validación de stock (permite a todos)
                                .requestMatchers(HttpMethod.GET, "/api/pedidos/validar-stock/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/imagenes/subir").hasRole("ADMIN")

// Usuarios
                                .requestMatchers(HttpMethod.POST, "/api/usuarios").permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/usuarios/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/usuarios/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/usuarios/**").hasRole("ADMIN")

// Auth
                                .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/auth/registro").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/auth/logout").permitAll()

// Carritos
                                .requestMatchers(HttpMethod.GET, "/api/carritos").hasAnyRole("CLIENTE", "ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/carritos").hasAnyRole("CLIENTE", "ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/carritos/**").hasAnyRole("CLIENTE", "ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/carritos/**").hasAnyRole("CLIENTE", "ADMIN")

// Pedidos
                                .requestMatchers(HttpMethod.GET, "/api/pedidos").hasAnyRole("CLIENTE", "ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/pedidos").hasAnyRole("CLIENTE", "ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/pedidos/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/pedidos/**").hasRole("ADMIN")

// Chats y mensajes
                                .requestMatchers("/api/chats", "/api/chats/**", "/api/mensajes", "/api/mensajes/**")
                                .hasAnyRole("CLIENTE", "ADMIN")
                                .requestMatchers("/ws/chat/**", "/ws/chat").permitAll()

// Categorías
                                .requestMatchers(HttpMethod.GET, "/api/categorias", "/api/categorias/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/categorias").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/categorias/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/categorias/**").hasRole("ADMIN")

// Atributos
                                .requestMatchers(HttpMethod.GET, "/api/atributos", "/api/atributos/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/atributos").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/atributos/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/atributos/**").hasRole("ADMIN")

// Valores de atributos
                                .requestMatchers(HttpMethod.GET, "/api/valores", "/api/valores/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/valores").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/valores/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/valores/**").hasRole("ADMIN")

// Producto - Valor Atributo
                                .requestMatchers(HttpMethod.GET, "/api/producto-valores", "/api/producto-valores/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/producto-valores").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/producto-valores/**").hasRole("ADMIN")

// Cualquier otra ruta autenticada
                                .requestMatchers("/api/assets/**").permitAll()
                                .requestMatchers("/api/uploads/**").permitAll()
                                .anyRequest().authenticated()


                )
                .httpBasic(httpBasic -> httpBasic.disable())
                .formLogin(form -> form.disable());

        http.addFilterBefore(jwtAuthenticationFilter,
                org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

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
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(List.of(frontendUrl, "http://localhost:4200", "http://localhost:8080"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
