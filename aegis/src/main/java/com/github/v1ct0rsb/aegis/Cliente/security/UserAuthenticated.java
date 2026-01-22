package com.github.v1ct0rsb.aegis.Cliente.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.github.v1ct0rsb.aegis.Cliente.entity.ClienteModel;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserAuthenticated implements UserDetails {

    private final ClienteModel clienteModel;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return this.clienteModel.getSenha();
    }

    @Override
    public String getUsername() {
        return this.clienteModel.getCpf();
    }

    //A conta AINDA É VÁLIDA?
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    //A conta está DESBLOQUEADA?
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    //A senha AINDA É VÁLIDA?
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    //O usuário está ATIVO no sistema?
    @Override
    public boolean isEnabled() {
        return this.clienteModel.getAtivo();
    }
}
