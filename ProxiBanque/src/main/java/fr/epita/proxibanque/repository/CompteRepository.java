package fr.epita.proxibanque.repository;

import fr.epita.proxibanque.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}
