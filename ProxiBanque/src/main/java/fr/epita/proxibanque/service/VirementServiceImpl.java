package fr.epita.proxibanque.service;

import fr.epita.proxibanque.dto.VirementRequest;
import fr.epita.proxibanque.dto.VirementResponse;
import fr.epita.proxibanque.entity.CompteCourant;
import fr.epita.proxibanque.exception.VirementRefuseException;
import fr.epita.proxibanque.repository.CompteCourantRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VirementServiceImpl implements VirementService {

    private final CompteCourantRepository repository;

    @PostConstruct
    void initDb() {
        CompteCourant source = new CompteCourant();
        source.setNumero("CC-001");
        source.setSolde(500);
        source.setDateOuverture(LocalDate.now());
        source.setDecouvertAutorise(1000);

        CompteCourant destinataire = new CompteCourant();
        destinataire.setNumero("CC-002");
        destinataire.setSolde(100);
        destinataire.setDateOuverture(LocalDate.now());

        repository.saveAll(List.of(source, destinataire));
    }

    @Transactional
    @Override
    public VirementResponse effectuer(VirementRequest demande) {
        if (demande.montant() <= 0) {
            throw new VirementRefuseException("Le montant doit être strictement positif");
        }

        CompteCourant source = repository.findById(demande.compteSourceId())
                .orElseThrow(() -> new VirementRefuseException("Le compte source n'existe pas"));
        CompteCourant destinataire = repository.findById(demande.compteDestinataireId())
                .orElseThrow(() -> new VirementRefuseException("Le compte destinataire n'existe pas"));

        if (source.getId().equals(destinataire.getId())) {
            throw new VirementRefuseException("Un compte ne peut pas effectuer un virement vers lui-même");
        }

        if (source.getSolde() + source.getDecouvertAutorise() < demande.montant()) {
            throw new VirementRefuseException("Fonds insuffisants");
        }

        source.setSolde(source.getSolde() - demande.montant());
        destinataire.setSolde(destinataire.getSolde() + demande.montant());

        repository.save(source);
        repository.save(destinataire);

        return new VirementResponse(
                source.getId(),
                destinataire.getId(),
                demande.montant(),
                source.getSolde(),
                destinataire.getSolde()
        );
    }

}
