package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.DatosAut;
import org.netD.netDatawatch.model.DatosMan;
import org.netD.netDatawatch.repository.DatosAutRepository;
import org.netD.netDatawatch.repository.DatosManRepository;
import org.netD.netDatawatch.service.DatosAutService;
import org.netD.netDatawatch.service.DatosManService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DatosManServiceImpl implements DatosManService
{
    private final DatosManRepository datosManRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DatosMan> findAll()
    {
        return datosManRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DatosMan> findById(Long id)
    {
        return datosManRepository.findById(id);
    }

    @Override
    @Transactional
    public DatosMan save(DatosMan datosMan)
    {
        return datosManRepository.save(datosMan);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        datosManRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return datosManRepository.existsById(id);
    }
}
