package org.netD.netDatawatch.repository;

import org.netD.netDatawatch.model.Dominio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DominioRepository extends JpaRepository<Dominio, Long>
{
}
