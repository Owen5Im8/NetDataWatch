package org.netD.netDatawatch.service;

import org.netD.netDatawatch.dto.Login;
import org.netD.netDatawatch.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    List<Usuario> findAll();
    Optional<Usuario> findById(Long id);
    Usuario save(Usuario usuarios);
    void deleteById(Long id);
    boolean existsById(Long id);
    Usuario findByLogin(Login login);
}
