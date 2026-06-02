package tg.oseor.backend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tg.oseor.backend.dtos.StatDTO;
import tg.oseor.backend.mappers.OseorMapper;
import tg.oseor.backend.repositories.StatRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatService {
    private final StatRepository statRepository;
    private final OseorMapper mapper;

    public List<StatDTO> getAllStats() {
        return mapper.toStatDTOList(statRepository.findAll());
    }
}
