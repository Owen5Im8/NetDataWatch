package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.Edita;
import org.netD.netDatawatch.model.Factura;
import org.netD.netDatawatch.repository.EditaRepository;
import org.netD.netDatawatch.repository.FacturaRepository;
import org.netD.netDatawatch.service.EditaService;
import org.netD.netDatawatch.service.FacturaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FacturaServiceImpl implements FacturaService
{
    private final FacturaRepository facturaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Factura> findAll()
    {
        return facturaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Factura> findById(Long id)
    {
        return facturaRepository.findById(id);
    }

    @Override
    @Transactional
    public Factura save(Factura factura)
    {
        return facturaRepository.save(factura);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        facturaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return facturaRepository.existsById(id);
    }
}
