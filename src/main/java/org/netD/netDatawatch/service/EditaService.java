package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.Edita;

import java.util.List;
import java.util.Optional;

public interface EditaService {
    // Consultar todos los clientes
    List<Edita> findAll();
    // Consultar un cliente por ID
    Optional<Edita> findById(Long id);
    // Guardar o actualizar un cliente
    Edita save(Edita edita);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
