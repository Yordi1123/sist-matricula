package com.uns.iexperimental.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.uns.iexperimental.model.Rol;
import com.uns.iexperimental.model.Usuario;
import com.uns.iexperimental.repository.UsuarioRepository;

@Component
public class UsuarioDataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(UsuarioDataInitializer.class);

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Value("${app.admin.nombre:Dirección Académica}")
    private String adminNombre;

    @Value("${app.admin.email:ceex@uns.edu.pe}")
    private String adminEmail;

    public UsuarioDataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        usuarioRepository.findByUsername(adminUsername).ifPresentOrElse(existing -> {
            if (existing.getNombreCompleto() != null && existing.getNombreCompleto().contains("Ã")) {
                existing.setNombreCompleto(adminNombre);
                usuarioRepository.save(existing);
                log.info("Nombre del usuario administrador corregido a UTF-8: '{}'", adminNombre);
            }
        }, () -> {
            if (adminPassword == null || adminPassword.isBlank()) {
                log.warn("No se creó el usuario administrador '{}': define APP_ADMIN_PASSWORD en tu archivo .env", adminUsername);
                return;
            }
            Usuario admin = new Usuario();
            admin.setUsername(adminUsername);
            admin.setNombreCompleto(adminNombre);
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRol(Rol.ADMIN);
            admin.setActivo(true);
            usuarioRepository.save(admin);
            log.info("Usuario administrador inicial creado: '{}' ({})", adminUsername, adminEmail);
        });
    }
}
