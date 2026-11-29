package com.example.demo.services;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.User;
import com.example.demo.repositories.IUserRepository;

@Service
public class UserServices {
    @Autowired
    private IUserRepository userRepository;

    public User createUser(User user) {
        // Mejora 4: no guardar usuarios sin nombre o sin correo
        if (!datosValidos(user)) {
            return null;
        }
        // insert into
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        // Mejora 2: findAll() devuelve un Iterable, no un ArrayList.
        // En vez de hacer un cast, se recorre y se agrega a una lista.
        List<User> users = new ArrayList<>();
        userRepository.findAll().forEach(users::add);
        return users;
    }

    public User getUserById(UUID id) {
        // Mejora 3: buscar un usuario por su id (null si no existe)
        return userRepository.findById(id).orElse(null);
    }

    public User updateUser(User user) {
        // validar que el usuario exista y que los datos sean validos
        if (!userExist(user.getId()) || !datosValidos(user)) {
            return null;
        }
        return userRepository.save(user);
    }

    public boolean deleteUser(UUID id) {
        // Mejora 3: eliminar solo si el usuario existe
        if (!userExist(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

    public boolean userExist(UUID id) {
        // Mejora 1: findById devuelve un Optional, que nunca es null,
        // por eso antes siempre daba true. existsById devuelve true o false.
        if (id == null) {
            return false;
        }
        return userRepository.existsById(id);
    }

    private boolean datosValidos(User user) {
        // nombre y correo son obligatorios, y el correo debe tener @
        return user.getNames() != null && !user.getNames().isBlank()
                && user.getEmail() != null && user.getEmail().contains("@");
    }
}
