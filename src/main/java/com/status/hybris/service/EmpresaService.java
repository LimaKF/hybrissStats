package com.status.hybris.service;

import com.status.hybris.model.Empresa;
import com.status.hybris.repository.EmpresaRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class EmpresaService {
    
    private final EmpresaRepository empresaRepository;
    private final PasswordEncoder passwordEncoder;

    public EmpresaService(EmpresaRepository empresaRepository, PasswordEncoder passwordEncoder) {
        this.empresaRepository = empresaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Empresa salvar(Empresa empresa) {
        // Criptografa a senha antes de salvar no banco
        if (empresa.getSenhaHash() != null && !empresa.getSenhaHash().startsWith("$2a$")) {
            empresa.setSenhaHash(passwordEncoder.encode(empresa.getSenhaHash()));
        }
        return empresaRepository.save(empresa);
    }

    public void deletar(Long id) {
        empresaRepository.deleteById(id);
    }

    public java.util.List<Empresa> listarTodos() {
        return empresaRepository.findAll();
    }
    
}