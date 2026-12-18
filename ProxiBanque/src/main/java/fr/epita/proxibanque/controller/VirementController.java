package fr.epita.proxibanque.controller;

import fr.epita.proxibanque.dto.VirementRequest;
import fr.epita.proxibanque.dto.VirementResponse;
import fr.epita.proxibanque.service.VirementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("virements")
@RequiredArgsConstructor
public class VirementController {
    // http://localhost:8080/virements

    private final VirementService service;

    @PostMapping
    VirementResponse effectuer(@RequestBody @Valid VirementRequest demande) {
        return service.effectuer(demande);
    }

}
