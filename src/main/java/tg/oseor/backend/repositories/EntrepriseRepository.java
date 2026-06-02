package tg.oseor.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tg.oseor.backend.entities.Entreprise;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
}
