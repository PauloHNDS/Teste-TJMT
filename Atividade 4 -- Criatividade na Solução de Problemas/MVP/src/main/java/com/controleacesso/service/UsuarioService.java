package com.controleacesso.service;

import com.controleacesso.model.usuario.Usuario;
import com.controleacesso.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrar(Usuario usuario) {
        return this.usuarioRepository.save(usuario);
    }

    public Usuario atualizar(Usuario usuario) {
        return this.usuarioRepository.save(usuario);
    }

    public void apagar(long id) {

        var usuario = this.usuarioRepository.findById(id);

        usuario.ifPresent(this.usuarioRepository::delete);

    }

}
