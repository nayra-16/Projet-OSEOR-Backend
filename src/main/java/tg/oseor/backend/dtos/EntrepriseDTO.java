package tg.oseor.backend.dtos;

import lombok.Data;

@Data
public class EntrepriseDTO {
    private Long id;
    private String name;
    private String secteur;
    private String description;
    private String logoUrl;
}
