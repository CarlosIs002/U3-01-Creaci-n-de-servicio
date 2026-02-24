package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public  class UsuarioService {
    private List<Usuario> usuarios = Arrays.asList(
            new Usuario(1, "Waibi Perez",18),
            new Usuario(2, "Carlitos Garcia",20),
            new Usuario(3, "Nieto Smith",21)
    );

    public List<Usuario> obtenerTodos() {
        return usuarios;
    }

    public Usuario obtenerPorId(int id) {
        return usuarios.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }
}