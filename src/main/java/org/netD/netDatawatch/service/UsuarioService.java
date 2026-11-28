package org.netD.netDatawatch.service;

import org.netD.netDatawatch.dto.Login;
import org.netD.netDatawatch.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    // Consultar todos los usuarios
    List<Usuario> findAll();
    // Consultar un usuario por ID
    Optional<Usuario> findById(Long id);
    // Guardar o actualizar un usuario
    Usuario save(Usuario usuarios);
    // Eliminar un usuario por ID
    void deleteById(Long id);
    // Verificar si existe un usuario
    boolean existsById(Long id);
    Usuario findByLogin(Login login);
}
