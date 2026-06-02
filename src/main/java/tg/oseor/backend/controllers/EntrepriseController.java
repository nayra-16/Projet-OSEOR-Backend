package tg.oseor.backend.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import tg.oseor.backend.dtos.EntrepriseDTO;
import tg.oseor.backend.services.EntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/api/entreprises")
@RequiredArgsConstructor
public class EntrepriseController {
    private final EntrepriseService entrepriseService;

    @GetMapping
    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }

    @GetMapping("/paginated")
    public Page<EntrepriseDTO> getEntreprisesPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return entrepriseService.getEntreprisesPaginated(PageRequest.of(page, size));
    }
}
