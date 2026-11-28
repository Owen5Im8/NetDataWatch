package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.Factura;
import org.netD.netDatawatch.model.Pedido;
import org.netD.netDatawatch.repository.FacturaRepository;
import org.netD.netDatawatch.repository.PedidoRepository;
import org.netD.netDatawatch.service.FacturaService;
import org.netD.netDatawatch.service.PedidoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService
{
    private final PedidoRepository pedidoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Pedido> findAll()
    {
        return pedidoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Pedido> findById(Long id)
    {
        return pedidoRepository.findById(id);
    }

    @Override
    @Transactional
    public Pedido save(Pedido pedido)
    {
        return pedidoRepository.save(pedido);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        pedidoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return pedidoRepository.existsById(id);
    }
}
