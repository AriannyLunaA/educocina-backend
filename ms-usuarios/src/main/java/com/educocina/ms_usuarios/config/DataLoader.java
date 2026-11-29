package com.educocina.ms_usuarios.config;

import com.educocina.ms_usuarios.model.Usuario;
import com.educocina.ms_usuarios.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;

    public DataLoader(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void run(String... args) {
        if (!usuarioRepository.existsByEmailIgnoreCase("estudiante@mastermartini.cl")) {
            usuarioRepository.save(new Usuario(
                    "María González",
                    "estudiante@mastermartini.cl",
                    "123456",
                    false,
                    false
            ));
        }

        if (!usuarioRepository.existsByEmailIgnoreCase("admin@mastermartini.cl")) {
            usuarioRepository.save(new Usuario(
                    "Chef Administrador",
                    "admin@mastermartini.cl",
                    "admin123",
                    true,
                    true
            ));
        }
    }
}