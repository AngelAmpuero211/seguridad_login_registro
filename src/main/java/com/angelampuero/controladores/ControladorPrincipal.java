package com.angelampuero.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.angelampuero.modelos.Usuario;
import com.angelampuero.servicios.ServicioUsuarios;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class ControladorPrincipal {

    @Autowired
    private ServicioUsuarios servicioUsuarios;
    
    @GetMapping("/")
    public String index(@ModelAttribute("nuevoUsuario") Usuario nuevoUsuario) {
        return "index";
    }
    @PostMapping("/procesa/registro")
    public String procesaRegistro(
        @Valid @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
        BindingResult resultado,
        HttpSession session) {
        servicioUsuarios.validarRegistro(nuevoUsuario, resultado);

        if (resultado.hasErrors()) {
            return "index"; 
        }
        Usuario usuarioRegistrado = servicioUsuarios.registro(nuevoUsuario);
        session.setAttribute("idUsuario", usuarioRegistrado.getId());
        return "redirect:/inicio"; // Redirige a /inicio
    }
    @PostMapping("/procesa/login")
    public String procesaLogin(
            @RequestParam("nombreUsuarioLogin") String nombreUsuarioLogin,
            @RequestParam("contrasenaLogin") String contrasenaLogin,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        BindingResult resultado = new org.springframework.validation.BeanPropertyBindingResult(nombreUsuarioLogin, "nombreUsuarioLogin");
   
        Usuario usuarioLogin = servicioUsuarios.login(nombreUsuarioLogin, contrasenaLogin, resultado);

        if (resultado.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.nombreUsuarioLogin", resultado);
            redirectAttributes.addFlashAttribute("nombreUsuarioLogin", nombreUsuarioLogin);
            return "redirect:/";
        }
        session.setAttribute("idUsuario", usuarioLogin.getId());
        return "redirect:/inicio";
    }
    @GetMapping("/inicio")
    public String inicio(HttpSession session, Model model) {
        if (session.getAttribute("idUsuario") == null) {
            return "redirect:/";
        }
        
        return "inicio";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}