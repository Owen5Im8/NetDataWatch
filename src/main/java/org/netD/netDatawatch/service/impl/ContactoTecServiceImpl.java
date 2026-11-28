package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.ContactoTec;
import org.netD.netDatawatch.repository.ContactoAdmRepository;
import org.netD.netDatawatch.repository.ContactoTecRepository;
import org.netD.netDatawatch.service.ContactoAdmService;
import org.netD.netDatawatch.service.ContactoTecService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContactoTecServiceImpl implements ContactoTecService
{
    private final ContactoTecRepository contactoTecRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ContactoTec> findAll()
    {
        return contactoTecRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ContactoTec> findById(Long id)
    {
        return contactoTecRepository.findById(id);
    }

    @Override
    @Transactional
    public ContactoTec save(ContactoTec contactoTec)
    {
        return contactoTecRepository.save(contactoTec);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        contactoTecRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return contactoTecRepository.existsById(id);
    }
}
