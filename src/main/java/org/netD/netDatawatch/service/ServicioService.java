package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.Servicio;

import java.util.List;
import java.util.Optional;

public interface ServicioService {
    // Consultar todos los clientes
    List<Servicio> findAll();
    // Consultar un cliente por ID
    Optional<Servicio> findById(Long id);
    // Guardar o actualizar un cliente
    Servicio save(Servicio servicio);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
