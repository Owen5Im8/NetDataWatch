package org.netD.netDatawatch.repository;

import org.netD.netDatawatch.model.Dominio;
import org.netD.netDatawatch.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Long>
{
}
