package org.example.reto4spring2.controller;

import jakarta.servlet.http.HttpSession;
import org.example.reto4spring2.entities.UserDB;
import org.example.reto4spring2.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador MVC encargado del login y logout.
 */
@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Muestra el formulario de login.
     */
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    /**
     * Procesa el login.
     */
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        UserDB user = userService.login(email, password);

        if (user != null) {
            session.setAttribute("usuarioLogueado", user);
            return "redirect:/hoteles";
        }

        model.addAttribute("error", "Email o contraseña incorrectos");
        return "login";
    }

    /**
     * Cierra sesión.
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/")
    public String inicio() {
        return "index";
    }
}