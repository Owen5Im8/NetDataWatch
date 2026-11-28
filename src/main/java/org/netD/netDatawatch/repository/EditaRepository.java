package org.netD.netDatawatch.repository;

import org.netD.netDatawatch.model.Dominio;
import org.netD.netDatawatch.model.Edita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EditaRepository extends JpaRepository<Edita, Long>
{
}
