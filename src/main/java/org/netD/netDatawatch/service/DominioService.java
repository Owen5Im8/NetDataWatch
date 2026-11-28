package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.Dominio;

import java.util.List;
import java.util.Optional;

public interface DominioService {
    // Consultar todos los clientes
    List<Dominio> findAll();
    // Consultar un cliente por ID
    Optional<Dominio> findById(Long id);
    // Guardar o actualizar un cliente
    Dominio save(Dominio dominio);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
