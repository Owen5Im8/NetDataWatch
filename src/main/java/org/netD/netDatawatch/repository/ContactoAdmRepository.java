package org.netD.netDatawatch.repository;

import org.netD.netDatawatch.model.ContactoAdm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactoAdmRepository extends JpaRepository<ContactoAdm, Long>
{
}
