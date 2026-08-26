package com.status.hybris.controller;

import com.status.hybris.model.Empresa;
import com.status.hybris.repository.EmpresaRepository;
import org.springframework.http.ResponseEntity;
// Importe a classe que você usa para hashear a senha (ex: BCryptPasswordEncoder)
import org.springframework.security.crypto.password.PasswordEncoder; 
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {

    private final EmpresaRepository empresaRepository;
    private final PasswordEncoder passwordEncoder;

    public EmpresaController(EmpresaRepository empresaRepository, PasswordEncoder passwordEncoder) {
        this.empresaRepository = empresaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping
    public ResponseEntity<Empresa> criarEmpresa(@RequestBody Empresa empresa) {
        if (empresaRepository.existsById(empresa.getLogin())) {
            return ResponseEntity.badRequest().build(); // Ou lançar exceção customizada
        }
        // Criptografando a senha antes de salvar
        empresa.setSenhaHash(passwordEncoder.encode(empresa.getSenhaHash()));
        Empresa salva = empresaRepository.save(empresa);
        return ResponseEntity.ok(salva);
    }

    @DeleteMapping("/{login}")
    public ResponseEntity<Void> deletarEmpresa(@PathVariable String login) {
        if (!empresaRepository.existsById(login)) {
            return ResponseEntity.notFound().build();
        }
        empresaRepository.deleteById(login);
        return ResponseEntity.noContent().build();
    }
}