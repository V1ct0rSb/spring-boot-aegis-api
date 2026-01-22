package com.github.v1ct0rsb.aegis.Cliente.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.github.v1ct0rsb.aegis.Cliente.exception.ClienteNaoEncontradoException;
import com.github.v1ct0rsb.aegis.Cliente.repository.ClienteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private final ClienteRepository repository;

    @Override
    public UserDetails loadUserByUsername(String cpf) throws UsernameNotFoundException {
        return repository.findByCpf(cpf)
                         .map(UserAuthenticated::new)
                         .orElseThrow(ClienteNaoEncontradoException::new);
    }
}
