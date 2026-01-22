package com.github.v1ct0rsb.aegis.Operador.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.github.v1ct0rsb.aegis.Operador.repository.OperadorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OperadorUserDetailsService implements UserDetailsService {
    private final OperadorRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return repository.findByEmail(email)
                         .map(OperadorUserDetails::new)
                         .orElseThrow(() -> new RuntimeException("O operador não foi encontrado"));
    }
}
