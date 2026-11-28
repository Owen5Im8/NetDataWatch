package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.Cliente;
import org.netD.netDatawatch.model.ContactoAdm;

import java.util.List;
import java.util.Optional;

public interface ContactoAdmService {
    // Consultar todos los clientes
    List<ContactoAdm> findAll();
    // Consultar un cliente por ID
    Optional<ContactoAdm> findById(Long id);
    // Guardar o actualizar un cliente
    ContactoAdm save(ContactoAdm contactoAdm);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
