package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.Pedido;
import org.netD.netDatawatch.model.Servicio;
import org.netD.netDatawatch.repository.PedidoRepository;
import org.netD.netDatawatch.repository.ServicioRepository;
import org.netD.netDatawatch.service.PedidoService;
import org.netD.netDatawatch.service.ServicioService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ServicioServiceImpl implements ServicioService
{
    private final ServicioRepository servicioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Servicio> findAll()
    {
        return servicioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Servicio> findById(Long id)
    {
        return servicioRepository.findById(id);
    }

    @Override
    @Transactional
    public Servicio save(Servicio servicio)
    {
        return servicioRepository.save(servicio);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        servicioRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return servicioRepository.existsById(id);
    }
}
