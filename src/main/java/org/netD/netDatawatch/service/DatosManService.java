package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.DatosMan;

import java.util.List;
import java.util.Optional;

public interface DatosManService {
    // Consultar todos los clientes
    List<DatosMan> findAll();
    // Consultar un cliente por ID
    Optional<DatosMan> findById(Long id);
    // Guardar o actualizar un cliente
    DatosMan save(DatosMan datosMan);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
