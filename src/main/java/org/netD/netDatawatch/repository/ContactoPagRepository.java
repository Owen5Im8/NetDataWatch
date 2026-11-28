package org.netD.netDatawatch.repository;

import org.netD.netDatawatch.model.ContactoPag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactoPagRepository extends JpaRepository<ContactoPag, Long>
{
}
