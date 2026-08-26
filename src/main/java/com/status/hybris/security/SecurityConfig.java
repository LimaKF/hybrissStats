package com.status.hybris.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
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
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    // ========================================================================
    // DIRETRIZ 1: GERENCIADOR DE AUTENTICAÇÃO
    // Fornece a instância que o AuthController usa para validar login e senha.
    // Sem ele, a injeção de dependência do login falha no momento do build.
    // ========================================================================
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    // ========================================================================
    // DIRETRIZ 2: ENCRIPTADOR DE SENHAS
    // Define o padrão BCrypt para a aplicação. É usado tanto para salvar
    // novas senhas (ex: no DataSeeder) quanto para comparar a senha digitada.
    // ========================================================================
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ========================================================================
    // DIRETRIZ 3: CADEIA DE FILTROS E REGRAS DE SEGURANÇA
    // Coração do Spring Security: desativa CSRF, impõe APIs Stateless e 
    // define quais rotas são públicas ou exigem o token JWT.
    // ========================================================================
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 3.1. Desativa proteção CSRF para permitir requisições POST, PUT e DELETE
            .csrf(csrf -> csrf.disable()) 
            
            // 3.2. Configura a API para não guardar sessão (Stateless - exigência do JWT)
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            
            // 3.3. Mapeamento de permissões de rotas
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/login").permitAll() // Rota de login é 100% livre
                .anyRequest().authenticated()                   // Qualquer outra rota exige token
            )
            
            // 3.4. Insere nosso filtro JWT antes do filtro de autenticação padrão do Spring
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}