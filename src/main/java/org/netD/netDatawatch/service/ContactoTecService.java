package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.ContactoTec;

import java.util.List;
import java.util.Optional;

public interface ContactoTecService {
    // Consultar todos los clientes
    List<ContactoTec> findAll();
    // Consultar un cliente por ID
    Optional<ContactoTec> findById(Long id);
    // Guardar o actualizar un cliente
    ContactoTec save(ContactoTec contactoTec);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
