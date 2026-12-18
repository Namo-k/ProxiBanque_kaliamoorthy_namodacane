package fr.epita.proxibanque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class Compte {

    @Id
    @GeneratedValue
    private Long id;

    private String numero;
    private double solde;
    private LocalDate dateOuverture;
    private double decouvertAutorise = 1000;

}
