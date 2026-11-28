package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.Dominio;
import org.netD.netDatawatch.model.Edita;
import org.netD.netDatawatch.repository.DominioRepository;
import org.netD.netDatawatch.repository.EditaRepository;
import org.netD.netDatawatch.service.DominioService;
import org.netD.netDatawatch.service.EditaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EditaServiceImpl implements EditaService
{
    private final EditaRepository editaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Edita> findAll()
    {
        return editaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Edita> findById(Long id)
    {
        return editaRepository.findById(id);
    }

    @Override
    @Transactional
    public Edita save(Edita edita)
    {
        return editaRepository.save(edita);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        editaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return editaRepository.existsById(id);
    }
}
