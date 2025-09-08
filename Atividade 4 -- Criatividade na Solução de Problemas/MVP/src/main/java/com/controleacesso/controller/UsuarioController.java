package com.controleacesso.controller;

import com.controleacesso.model.usuario.Usuario;
import com.controleacesso.repository.UsuarioRepository;
import com.controleacesso.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/usuario")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioRepository usuarioRepository, UsuarioService usuarioService) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<Usuario> getUser() {
        return usuarioRepository.findAll();
    }

    @GetMapping("{id}")
    public Optional<Usuario> getById(long id) {
        return usuarioRepository.findById(id);
    }

    @PostMapping
    public Usuario cadastra(Usuario usuario) {
        return usuarioService.cadastrar(usuario);
    }

    @PutMapping("{id}")
    public Usuario atualizar(Usuario usuario) {
        return usuarioService.atualizar(usuario);
    }

    @DeleteMapping("{id}")
    public void apagar(long id) {
        usuarioService.apagar(id);
    }

}
