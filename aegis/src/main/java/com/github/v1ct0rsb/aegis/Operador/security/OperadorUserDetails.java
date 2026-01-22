package com.github.v1ct0rsb.aegis.Operador.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.github.v1ct0rsb.aegis.Operador.entity.OperadorModel;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class OperadorUserDetails implements UserDetails {

    private final OperadorModel operadorModel;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return this.operadorModel.getSenha();
    }

    @Override
    public String getUsername() {
        return this.operadorModel.getEmail(); // AQUI É A DIFERENÇA!
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.operadorModel.getAtivo();
    }
}
