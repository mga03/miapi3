package com.miempresa.miapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.miempresa.miapi.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
