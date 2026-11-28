package org.netD.netDatawatch.repository;

import org.netD.netDatawatch.model.ContactoAdm;
import org.netD.netDatawatch.model.DatosAut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DatosAutRepository extends JpaRepository<DatosAut, Long>
{
}
