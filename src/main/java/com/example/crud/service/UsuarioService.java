package com.example.crud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.crud.entity.Usuario;
import com.example.crud.repository.UsuarioRepository;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario cadastrar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario procurar(Long id){
        Usuario usuario = procurarUsuario(id);

        return usuario;
    }

    public Usuario alterar(Usuario novosDados, Long id){
        Usuario usuario = procurar(id);
        usuario.setNome(novosDados.getNome());
        usuario.setEmail(novosDados.getEmail());

        return usuarioRepository.save(usuario);
    }

    public void deletar(Long id) {
        procurar(id);

        usuarioRepository.deleteById(id);
    }

    private Usuario procurarUsuario(Long id){
        Optional<Usuario> optionalUsuario = usuarioRepository.findById(id);
        if(optionalUsuario.isEmpty()){
            throw new RuntimeException("Usuário inexistente");
        }

        Usuario usuario = optionalUsuario.get();
        return usuario;
    }

}
