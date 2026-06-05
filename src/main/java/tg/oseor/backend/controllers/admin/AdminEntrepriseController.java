package tg.oseor.backend.controllers.admin;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tg.oseor.backend.dtos.EntrepriseDTO;
import tg.oseor.backend.services.EntrepriseService;
import java.util.List;

@RestController
@RequestMapping("/api/admin/entreprises")
@RequiredArgsConstructor
public class AdminEntrepriseController {
    private final EntrepriseService service;

    @GetMapping
    public ResponseEntity<List<EntrepriseDTO>> getAll() {
        return ResponseEntity.ok(service.getAllEntreprises());
    }

    @PostMapping
    public ResponseEntity<EntrepriseDTO> create(@RequestBody EntrepriseDTO dto) {
        return ResponseEntity.ok(service.createEntreprise(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntrepriseDTO> update(@PathVariable Long id, @RequestBody EntrepriseDTO dto) {
        return ResponseEntity.ok(service.updateEntreprise(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteEntreprise(id);
        return ResponseEntity.ok().build();
    }
}
