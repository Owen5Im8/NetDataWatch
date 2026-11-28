package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.Factura;

import java.util.List;
import java.util.Optional;

public interface FacturaService {
    // Consultar todos los clientes
    List<Factura> findAll();
    // Consultar un cliente por ID
    Optional<Factura> findById(Long id);
    // Guardar o actualizar un cliente
    Factura save(Factura factura);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
