package fr.epita.proxibanque.service;

import fr.epita.proxibanque.dto.VirementRequest;
import fr.epita.proxibanque.dto.VirementResponse;

public interface VirementService {

    VirementResponse effectuer(VirementRequest demande);

}
