package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.api.exception.ContactsNotFoundException;
import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.persistence.repository.ContactsRepository;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.persistence.repository.PhoneCodeRepository;
import by.javaguru.profiler.usecasses.ContactsService;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import by.javaguru.profiler.usecasses.mapper.ContactsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ContactsServiceImpl implements ContactsService {

    private final ContactsMapper contactsMapper;
    private final CurriculumVitaeRepository curriculumVitaeRepository;
    private final PhoneCodeRepository phoneCodeRepository;
    private final ContactsRepository contactsRepository;

    @Override
    @Transactional
    public ContactsResponseDto saveContacts(ContactsRequestDto requestDto, String uuid) {
        CurriculumVitae curriculumVitae = curriculumVitaeRepository.getWithContactsByUuid(uuid);
        if (curriculumVitae.getContacts() != null) throw new BadRequestException("Contact already exists");
        PhoneCode phoneCode = phoneCodeRepository.getReferenceById(requestDto.phoneCodeId());
        Contacts contacts = contactsMapper.toEntity(requestDto, phoneCode, curriculumVitae.getId());
        curriculumVitae.setContacts(contacts);
        return contactsMapper.toDto(contacts);
    }

    @Override
    @Transactional
    public ContactsResponseDto updateContacts(ContactsRequestDto requestDto, String uuid) {
        Contacts contacts = getContactByCVUuid(uuid);
        PhoneCode phoneCode = phoneCodeRepository.getReferenceById(requestDto.phoneCodeId());
        contactsMapper.updateEntityFromDto(requestDto, contacts, phoneCode);
        return contactsMapper.toDto(contacts);
    }

    @Override
    @Transactional(readOnly = true)
    public ContactsResponseDto getContacts(String uuid) {
        Contacts contacts = contactsRepository.findByCVUuidAndFetchPhoneCode(uuid);
        if (contacts == null) throw new ContactsNotFoundException("Contact not found");
        return contactsMapper.toDto(contacts);
    }

    @Override
    @Transactional
    public void deleteContacts(String uuid) {
        CurriculumVitae curriculumVitae = curriculumVitaeRepository.getWithContactsByUuid(uuid);
        curriculumVitae.setContacts(null);
    }

    private Contacts getContactByCVUuid(String uuid) {
        Contacts contacts = contactsRepository.findByCVUuid(uuid);
        if (contacts == null) throw new ContactsNotFoundException("Contact not found");
        return contacts;
    }
}
