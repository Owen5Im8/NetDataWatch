package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.DatosAut;

import java.util.List;
import java.util.Optional;

public interface DatosAutService {
    // Consultar todos los clientes
    List<DatosAut> findAll();
    // Consultar un cliente por ID
    Optional<DatosAut> findById(Long id);
    // Guardar o actualizar un cliente
    DatosAut save(DatosAut datosAut);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
