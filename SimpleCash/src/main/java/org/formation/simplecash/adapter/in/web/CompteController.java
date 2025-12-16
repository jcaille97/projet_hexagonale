package org.formation.simplecash.adapter.in.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.simplecash.application.port.in.CompteUseCase;
import org.formation.simplecash.dto.OperationMontantDto;
import org.formation.simplecash.dto.VirementDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
public class CompteController {
    private final CompteUseCase compteUseCase;

    @GetMapping("/courant/{id}/solde")
    public ResponseEntity<BigDecimal> getSoldeCompteCourant(@PathVariable Long id) {
        return ResponseEntity.ok(compteUseCase.recupererSoldeCompteCourant(id));
    }

    @GetMapping("/epargne/{id}/solde")
    public ResponseEntity<BigDecimal> getSoldeCompteEpargne(@PathVariable Long id) {
        return ResponseEntity.ok(compteUseCase.recupererSoldeCompteEpargne(id));
    }

    @PostMapping("/courant/{id}/credit")
    public ResponseEntity<Void> creditCompteCourant(@PathVariable Long id,
                                                    @RequestBody @Valid OperationMontantDto dto) {
        compteUseCase.crediterCompteCourant(id, dto.montant());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/courant/{id}/debit")
    public ResponseEntity<Void> debitCompteCourant(@PathVariable Long id,
                                                   @RequestBody @Valid OperationMontantDto dto) {
        compteUseCase.debiterCompteCourant(id, dto.montant());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/epargne/{id}/credit")
    public ResponseEntity<Void> creditCompteEpargne(@PathVariable Long id,
                                                    @RequestBody @Valid OperationMontantDto dto) {
        compteUseCase.crediterCompteEpargne(id, dto.montant());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/epargne/{id}/debit")
    public ResponseEntity<Void> debitCompteEpargne(@PathVariable Long id,
                                                   @RequestBody @Valid OperationMontantDto dto) {
        compteUseCase.debiterCompteEpargne(id, dto.montant());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/courant/virement")
    public ResponseEntity<Void> virementCourantVersCourant(@RequestBody @Valid VirementDto dto) {
        compteUseCase.virementCourantVersCourant(
                dto.idSource(),
                dto.idDestination(),
                dto.montant()
        );
        return ResponseEntity.noContent().build();
    }
}
