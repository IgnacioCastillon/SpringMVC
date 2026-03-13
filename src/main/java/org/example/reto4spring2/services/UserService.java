package org.example.reto4spring2.services;

import org.example.reto4spring2.entities.UserDB;
import org.example.reto4spring2.repositories.UserRepository;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la lógica de autenticación.
 */
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Comprueba si existe un usuario con email y password.
     */
    public UserDB login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password).orElse(null);
    }
}