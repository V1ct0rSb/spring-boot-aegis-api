package com.github.v1ct0rsb.aegis.Cliente.security;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final UserDetailsService clienteUserDetailsService;
    private final UserDetailsService operadorUserDetailsService;
    @Value("${jwt.private.key}")
    private RSAPrivateKey priv;
    @Value("${jwt.public.key}")
    private RSAPublicKey key;

    // Construtor MANUAL com @Qualifier
    public SecurityConfig(
        @Qualifier("userDetailsServiceImpl") UserDetailsService clienteUserDetailsService,
        @Qualifier("operadorUserDetailsService") UserDetailsService operadorUserDetailsService
    ) {
        this.clienteUserDetailsService = clienteUserDetailsService;
        this.operadorUserDetailsService = operadorUserDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity.csrf(csrf -> csrf.disable())
                           .authorizeHttpRequests(auth -> auth
                               .requestMatchers(HttpMethod.POST, "/operadores", "/operadores/login")
                               .permitAll()
                               .requestMatchers(HttpMethod.POST, "/clientes", "/clientes/login")
                               .permitAll()
                               .requestMatchers("/authenticate")
                               .permitAll()
                               .anyRequest()
                               .authenticated())
                           .oauth2ResourceServer(conf -> conf.jwt())
                           .build();
    }

    @Primary
    @Bean(name = "clienteAuthenticationManager")
    public AuthenticationManager clienteAuthenticationManager() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(clienteUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(provider);
    }

    @Bean(name = "operadorAuthenticationManager")
    public AuthenticationManager operadorAuthenticationManager() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(operadorUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(provider);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder.withPublicKey(key)
                               .build();
    }

    @Bean
    JwtEncoder jwtEncoder() {
        var jwk = new RSAKey.Builder(key).privateKey(priv)
                                         .build();
        var jwks = new ImmutableJWKSet<>(new JWKSet(jwk));
        return new NimbusJwtEncoder(jwks);
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return web ->
            web.ignoring()
               .requestMatchers(
                   "/v2/api-docs/**",
                   "/v3/api-docs/**",
                   "/swagger-resources/**",
                   "/swagger-ui.html",
                   "/swagger-ui/**",
                   "/webjars/**"
               );
    }
}
