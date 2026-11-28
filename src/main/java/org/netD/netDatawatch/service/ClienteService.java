package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.Cliente;
import org.netD.netDatawatch.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface ClienteService {
    // Consultar todos los clientes
    List<Cliente> findAll();
    // Consultar un cliente por ID
    Optional<Cliente> findById(Long id);
    // Guardar o actualizar un cliente
    Cliente save(Cliente cliente);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
