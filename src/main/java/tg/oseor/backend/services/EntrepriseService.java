package tg.oseor.backend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tg.oseor.backend.dtos.EntrepriseDTO;
import tg.oseor.backend.mappers.OseorMapper;
import tg.oseor.backend.repositories.EntrepriseRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrepriseService {
    private final EntrepriseRepository entrepriseRepository;
    private final OseorMapper mapper;

    public List<EntrepriseDTO> getAllEntreprises() {
        return mapper.toEntrepriseDTOList(entrepriseRepository.findAll());
    }

    public EntrepriseDTO createEntreprise(EntrepriseDTO dto) {
        tg.oseor.backend.entities.Entreprise entity = mapper.toEntrepriseEntity(dto);
        return mapper.toEntrepriseDTO(entrepriseRepository.save(entity));
    }

    public EntrepriseDTO updateEntreprise(Long id, EntrepriseDTO dto) {
        tg.oseor.backend.entities.Entreprise entity = entrepriseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entreprise not found"));
        entity.setName(dto.getName());
        entity.setSecteur(dto.getSecteur());
        entity.setDescription(dto.getDescription());
        entity.setLogoUrl(dto.getLogoUrl());
        return mapper.toEntrepriseDTO(entrepriseRepository.save(entity));
    }

    public void deleteEntreprise(Long id) {
        entrepriseRepository.deleteById(id);
    }

    public Page<EntrepriseDTO> getEntreprisesPaginated(Pageable pageable) {
        return entrepriseRepository.findAll(pageable).map(mapper::toEntrepriseDTO);
    }
}
