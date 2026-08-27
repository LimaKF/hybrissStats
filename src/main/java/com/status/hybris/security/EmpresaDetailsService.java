package com.status.hybris.security;

import com.status.hybris.model.Empresa;
import com.status.hybris.repository.EmpresaRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class EmpresaDetailsService implements UserDetailsService {

    private final EmpresaRepository empresaRepository;

    public EmpresaDetailsService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Empresa empresa = empresaRepository.findByLogin(login)
            .orElseThrow(() -> new UsernameNotFoundException("Empresa não encontrada: " + login));

        return new User(empresa.getLogin(), empresa.getSenhaHash(), Collections.emptyList());
    }
}