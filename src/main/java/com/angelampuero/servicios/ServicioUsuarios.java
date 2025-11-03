package com.angelampuero.servicios;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.angelampuero.modelos.Usuario;
import com.angelampuero.repositorios.RepositorioUsuarios;

@Service
public class ServicioUsuarios {

    @Autowired
    private RepositorioUsuarios repositorioUsuarios;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;


    public Usuario registro(Usuario nuevoUsuario) {
        String hashed = bCryptPasswordEncoder.encode(nuevoUsuario.getContrasena());
        nuevoUsuario.setContrasena(hashed);
        return repositorioUsuarios.save(nuevoUsuario);
    }
    public void validarRegistro(Usuario nuevoUsuario, BindingResult resultado) {
        Optional<Usuario> usuarioExistente = repositorioUsuarios.findByNombreUsuario(nuevoUsuario.getNombreUsuario());
        if (usuarioExistente.isPresent()) {
            resultado.rejectValue("nombreUsuario", "Unique", "¡Ese nombre de usuario ya está en uso!");
        }
        if (!nuevoUsuario.getContrasena().equals(nuevoUsuario.getConfirmacionContrasena())) {
            resultado.rejectValue("confirmacionContrasena", "Matches", "Las contraseñas no coinciden.");
        }
    }

    public Usuario login(String nombreUsuarioLogin, String contrasenaLogin, BindingResult resultado) {
        
        Optional<Usuario> usuarioOp = repositorioUsuarios.findByNombreUsuario(nombreUsuarioLogin);
        
        if (usuarioOp.isEmpty()) {
            resultado.rejectValue("nombreUsuarioLogin", "Auth", "Credenciales inválidas.");
            return null;
        }

        Usuario usuario = usuarioOp.get();
        
        if (!bCryptPasswordEncoder.matches(contrasenaLogin, usuario.getContrasena())) {
            resultado.rejectValue("contrasenaLogin", "Auth", "Credenciales inválidas.");
            return null;
        }
        return usuario;
    }
}