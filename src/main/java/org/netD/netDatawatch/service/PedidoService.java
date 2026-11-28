package org.netD.netDatawatch.service;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.Pedido;

import java.util.List;
import java.util.Optional;

public interface PedidoService {
    // Consultar todos los clientes
    List<Pedido> findAll();
    // Consultar un cliente por ID
    Optional<Pedido> findById(Long id);
    // Guardar o actualizar un cliente
    Pedido save(Pedido pedido);
    // Eliminar un cliente por ID
    void deleteById(Long id);
    // Verificar si existe un cliente
    boolean existsById(Long id);
}
