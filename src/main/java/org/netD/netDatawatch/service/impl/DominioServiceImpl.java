package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.DatosMan;
import org.netD.netDatawatch.model.Dominio;
import org.netD.netDatawatch.repository.DatosManRepository;
import org.netD.netDatawatch.repository.DominioRepository;
import org.netD.netDatawatch.service.DatosManService;
import org.netD.netDatawatch.service.DominioService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DominioServiceImpl implements DominioService
{
    private final DominioRepository dominioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Dominio> findAll()
    {
        return dominioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Dominio> findById(Long id)
    {
        return dominioRepository.findById(id);
    }

    @Override
    @Transactional
    public Dominio save(Dominio dominio)
    {
        return dominioRepository.save(dominio);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        dominioRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return dominioRepository.existsById(id);
    }
}
