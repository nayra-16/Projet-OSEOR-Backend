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

    public Page<EntrepriseDTO> getEntreprisesPaginated(Pageable pageable) {
        return entrepriseRepository.findAll(pageable).map(mapper::toEntrepriseDTO);
    }
}
