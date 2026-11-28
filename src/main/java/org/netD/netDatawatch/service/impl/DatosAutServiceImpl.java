package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.Cliente;
import org.netD.netDatawatch.model.DatosAut;
import org.netD.netDatawatch.repository.ClienteRepository;
import org.netD.netDatawatch.repository.DatosAutRepository;
import org.netD.netDatawatch.service.ClienteService;
import org.netD.netDatawatch.service.DatosAutService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DatosAutServiceImpl implements DatosAutService
{
    private final DatosAutRepository datosAutRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DatosAut> findAll()
    {
        return datosAutRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DatosAut> findById(Long id)
    {
        return datosAutRepository.findById(id);
    }

    @Override
    @Transactional
    public DatosAut save(DatosAut datosAut)
    {
        return datosAutRepository.save(datosAut);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        datosAutRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return datosAutRepository.existsById(id);
    }
}
