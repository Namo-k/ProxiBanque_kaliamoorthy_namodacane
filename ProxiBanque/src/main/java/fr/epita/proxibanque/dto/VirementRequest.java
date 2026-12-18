package fr.epita.proxibanque.dto;

import jakarta.validation.constraints.Positive;

public record VirementRequest(
        Long compteSourceId,
        Long compteDestinataireId,
        @Positive(message = "Le montant doit être strictement positif")
        double montant) {
}
