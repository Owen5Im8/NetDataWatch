package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.ContactoPag;

import java.util.List;
import java.util.Optional;

public interface ContactoPagService {
    // Consultar todos los clientes
    List<ContactoPag> findAll();
    // Consultar un cliente por ID
    Optional<ContactoPag> findById(Long id);
    // Guardar o actualizar un cliente
    ContactoPag save(ContactoPag contactoPag);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
