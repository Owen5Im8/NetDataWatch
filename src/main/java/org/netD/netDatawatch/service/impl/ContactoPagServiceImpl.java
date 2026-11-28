package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.ContactoPag;
import org.netD.netDatawatch.repository.ContactoAdmRepository;
import org.netD.netDatawatch.repository.ContactoPagRepository;
import org.netD.netDatawatch.service.ContactoAdmService;
import org.netD.netDatawatch.service.ContactoPagService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContactoPagServiceImpl implements ContactoPagService
{
    private final ContactoPagRepository contactoPagRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ContactoPag> findAll()
    {
        return contactoPagRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ContactoPag> findById(Long id)
    {
        return contactoPagRepository.findById(id);
    }

    @Override
    @Transactional
    public ContactoPag save(ContactoPag contactoPag)
    {
        return contactoPagRepository.save(contactoPag);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        contactoPagRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return contactoPagRepository.existsById(id);
    }
}
