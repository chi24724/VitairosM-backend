package cl.duoc.vitairos.registros.repository;

import cl.duoc.vitairos.registros.model.RegistroEmocionalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistroEmocionalRepository extends JpaRepository<RegistroEmocionalEntity, Long> {
}