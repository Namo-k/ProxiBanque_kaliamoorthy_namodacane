package fr.epita.proxibanque.repository;

import fr.epita.proxibanque.entity.CompteCourant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteCourantRepository extends JpaRepository<CompteCourant, Long> {
}
