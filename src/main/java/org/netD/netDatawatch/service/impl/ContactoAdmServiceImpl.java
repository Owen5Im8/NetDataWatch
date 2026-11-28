package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.Cliente;
import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.repository.ClienteRepository;
import org.netD.netDatawatch.repository.ContactoAdmRepository;
import org.netD.netDatawatch.service.ClienteService;
import org.netD.netDatawatch.service.ContactoAdmService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContactoAdmServiceImpl implements ContactoAdmService
{
    private final ContactoAdmRepository contactoAdmRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ContactoAdm> findAll()
    {
        return contactoAdmRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ContactoAdm> findById(Long id)
    {
        return contactoAdmRepository.findById(id);
    }

    @Override
    @Transactional
    public ContactoAdm save(ContactoAdm contactoAdm)
    {
        return contactoAdmRepository.save(contactoAdm);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        contactoAdmRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return contactoAdmRepository.existsById(id);
    }
}
