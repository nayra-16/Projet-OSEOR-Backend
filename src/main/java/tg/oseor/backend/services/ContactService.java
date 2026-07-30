package tg.oseor.backend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tg.oseor.backend.dtos.ContactDTO;
import tg.oseor.backend.entities.Contact;
import tg.oseor.backend.mappers.OseorMapper;
import tg.oseor.backend.repositories.ContactRepository;

@Service
@RequiredArgsConstructor
public class ContactService {
    private final ContactRepository contactRepository;
    private final OseorMapper mapper;
    private final EmailService emailService;

    public ContactDTO saveContact(ContactDTO contactDTO) {
        Contact contact = mapper.toContactEntity(contactDTO);
        Contact savedContact = contactRepository.save(contact);
        emailService.sendContactNotification(mapper.toContactDTO(savedContact));
        return mapper.toContactDTO(savedContact);
    }

    public java.util.List<ContactDTO> getAllContacts() {
        return mapper.toContactDTOList(contactRepository.findAll());
    }

    public void deleteContact(Long id) {
        contactRepository.deleteById(id);
    }
}
