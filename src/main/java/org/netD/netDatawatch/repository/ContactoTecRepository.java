package org.netD.netDatawatch.repository;

import org.netD.netDatawatch.model.ContactoTec;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactoTecRepository extends JpaRepository<ContactoTec, Long>
{
}
