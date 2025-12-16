package org.formation.simplecash.adapter.in.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.simplecash.application.port.in.ClientUseCase;
import org.formation.simplecash.dto.ClientCreateDto;
import org.formation.simplecash.dto.ClientDto;
import org.formation.simplecash.dto.ClientUpdateDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientUseCase clientUseCase;

    @PostMapping
    public ClientDto createClient(@RequestBody @Valid ClientCreateDto dto) {
        return clientUseCase.creerClient(dto);
    }

    @GetMapping("{id}")
    public ResponseEntity<ClientDto> getClient(@PathVariable Long id) {
        return clientUseCase.recupererClient(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}")
    public ResponseEntity<ClientDto> updateClient(@PathVariable Long id,
                                                  @RequestBody @Valid ClientUpdateDto dto) {
        return clientUseCase.modifierClient(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        boolean deleted = clientUseCase.supprimerClient(id);

        if (!deleted) {
            return ResponseEntity.notFound().build(); // 404 si client inexistant
        }

        return ResponseEntity.noContent().build();
    }
}
