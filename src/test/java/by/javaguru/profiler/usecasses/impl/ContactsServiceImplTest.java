package by.javaguru.profiler.usecasses.impl;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.api.exception.ContactsNotFoundException;
import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.persistence.repository.ContactsRepository;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.persistence.repository.PhoneCodeRepository;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import by.javaguru.profiler.usecasses.mapper.ContactsMapper;
import by.javaguru.profiler.util.ContactsTestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ContactsServiceImplTest {

    @Mock
    private ContactsRepository contactsRepository;

    @Mock
    private CurriculumVitaeRepository curriculumVitaeRepository;

    @Mock
    private PhoneCodeRepository phoneCodeRepository;

    @Mock
    private ContactsMapper contactsMapper;

    @InjectMocks
    private ContactsServiceImpl contactsService;

    private ContactsRequestDto requestDto;
    private Contacts contacts;
    private ContactsResponseDto responseDto;
    private CurriculumVitae cv;
    private PhoneCode phoneCode;

    @BeforeEach
    void setUp() {
        requestDto = ContactsTestData.createContactsRequestDto().build();
        contacts = ContactsTestData.createContacts().build();
        responseDto = ContactsTestData.createContactsResponseDto().build();
        phoneCode = ContactsTestData.getPhoneCode();
        cv = new CurriculumVitae();
        cv.setId(1L);
    }

    @Test
    void saveContacts_shouldSaveSuccessfully() {
        cv.setContacts(null);
        String uuid = ContactsTestData.CV_UUID;

        when(curriculumVitaeRepository.getWithContactsByUuid(uuid)).thenReturn(cv);
        when(phoneCodeRepository.getReferenceById(requestDto.phoneCodeId())).thenReturn(phoneCode);
        when(contactsMapper.toEntity(requestDto, phoneCode, cv.getId())).thenReturn(contacts);
        when(contactsMapper.toDto(contacts)).thenReturn(responseDto);

        ContactsResponseDto result = contactsService.saveContacts(requestDto, uuid);

        assertNotNull(result);
        assertEquals(responseDto, result);

        verify(curriculumVitaeRepository).getWithContactsByUuid(uuid);
        verify(contactsMapper).toEntity(requestDto, phoneCode, cv.getId());
        verify(contactsMapper).toDto(contacts);
    }

    @Test
    void saveContacts_shouldThrowExceptionIfContactsExist() {

        CurriculumVitae cv = new CurriculumVitae();
        cv.setContacts(new Contacts());
        when(curriculumVitaeRepository.getWithContactsByUuid(ContactsTestData.CV_UUID))
                .thenReturn(cv);

        BadRequestException exception = assertThrows(BadRequestException.class, () -> {
            contactsService.saveContacts(requestDto, ContactsTestData.CV_UUID);
        });

        assertEquals("Contact already exists", exception.getMessage());
    }

    @Test
    void updateContacts_shouldUpdateSuccessfully() {
        String uuid = ContactsTestData.CV_UUID;

        when(contactsRepository.findByCVUuid(uuid)).thenReturn(contacts);
        when(phoneCodeRepository.getReferenceById(requestDto.phoneCodeId())).thenReturn(phoneCode);
        doNothing().when(contactsMapper).updateEntityFromDto(requestDto, contacts, phoneCode);
        when(contactsMapper.toDto(contacts)).thenReturn(responseDto);

        ContactsResponseDto result = contactsService.updateContacts(requestDto, uuid);

        assertNotNull(result);
        assertEquals(responseDto, result);

        verify(contactsMapper).updateEntityFromDto(requestDto, contacts, phoneCode);
        verify(contactsRepository, never()).save(any());
    }

    @Test
    void updateContacts_shouldThrowExceptionIfContactsNotFound() {
        String uuid = ContactsTestData.CV_UUID;

        when(contactsRepository.findByCVUuid(uuid)).thenReturn(null);

        assertThrows(ContactsNotFoundException.class, () -> contactsService.updateContacts(requestDto, uuid));
    }

    @Test
    void getContacts_shouldReturnContacts() {
        String uuid = ContactsTestData.CV_UUID;

        when(contactsRepository.findByCVUuidAndFetchPhoneCode(uuid)).thenReturn(contacts);
        when(contactsMapper.toDto(contacts)).thenReturn(responseDto);

        ContactsResponseDto result = contactsService.getContacts(uuid);

        assertNotNull(result);
        assertEquals(responseDto, result);
    }

    @Test
    void getContacts_shouldThrowExceptionIfContactsNotFound() {
        String uuid = ContactsTestData.CV_UUID;

        when(contactsRepository.findByCVUuidAndFetchPhoneCode(uuid)).thenReturn(null);

        assertThrows(ContactsNotFoundException.class, () -> contactsService.getContacts(uuid));

        verify(contactsMapper, never()).toDto(any());
    }

    @Test
    void deleteContacts_shouldDeleteSuccessfully() {
        String uuid = ContactsTestData.CV_UUID;
        cv.setContacts(contacts);

        when(curriculumVitaeRepository.getWithContactsByUuid(uuid)).thenReturn(cv);

        contactsService.deleteContacts(uuid);

        assertNull(cv.getContacts());
        verify(contactsRepository, never()).delete(any());
        verify(contactsRepository, never()).deleteById(any());
        verify(curriculumVitaeRepository).getWithContactsByUuid(uuid);
    }
}
