package org.netD.netDatawatch.repository;

import org.netD.netDatawatch.model.DatosMan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DatosManRepository extends JpaRepository<DatosMan, Long>
{
}
