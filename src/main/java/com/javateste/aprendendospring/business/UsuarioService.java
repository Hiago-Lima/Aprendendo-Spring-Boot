package com.javateste.aprendendospring.business;

import com.javateste.aprendendospring.infrastructure.exceptions.ResourceNotFoundException;
import com.javateste.aprendendospring.infrastructure.repository.UsuarioRepository;
import com.javateste.aprendendospring.infrastructure.entity.Usuario;
import com.javateste.aprendendospring.infrastructure.exceptions.ConflictException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository; // esse campo nao muda por conta do final
    private final PasswordEncoder passwordEncoder;

    public Usuario salvaUsuario(Usuario usuario) { //resposavel por salvar o usuario
        try { //exceçoes de regras de negocio
            emailExiste(usuario.getEmail());
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return usuarioRepository.save(usuario);
        } catch (ConflictException e) {
            throw new ConflictException("Email ja cadastrado", e.getCause());
        }

    }

    public void emailExiste(String email) { //responsavel  por verificar
        try {
            boolean existe = verificaEmailExistente(email);
            if (existe) {
                throw new ConflictException("Email já cadastrado" + email);
            }

        } catch (ConflictException e) {
            throw new ConflictException("Email já cadastrado" + e.getCause());
        }
    }
    public boolean verificaEmailExistente (String email){ //responsavel por chamar
        return usuarioRepository.existsByEmail(email);
    }

    public Usuario buscarUsuarioPorEmail(String email){
        return usuarioRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("email nao encontrado " + email));
    }

    public void deletaUsuarioPorEmail(String email){
        usuarioRepository.deleteByEmail(email);
    }
}
