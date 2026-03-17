package com.example.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.crud.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
}
