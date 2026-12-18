package fr.epita.proxibanque.dto;

public record VirementResponse(
        Long compteSourceId,
        Long compteDestinataireId,
        double montant,
        double soldeSource,
        double soldeDestinataire) {
}
