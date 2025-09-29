package by.javaguru.profiler.usecasses.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import by.javaguru.profiler.util.ContactsTestData;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

class ContactsMapperTest {

    private final ContactsMapper contactsMapper = Mappers.getMapper(ContactsMapper.class);

    @Test
    void toDto_shouldMapAllFields() {
        Contacts contacts = ContactsTestData.createContacts().build();

        ContactsResponseDto dto = contactsMapper.toDto(contacts);

        assertNotNull(dto);
        assertEquals(contacts.getPhoneCode().getId(), dto.phoneCodeId());
        assertEquals(contacts.getPhoneCode().getCode(), dto.phoneCode());
        assertEquals(contacts.getPhoneNumber(), dto.phoneNumber());
        assertEquals(contacts.getEmail(), dto.email());
        assertEquals(contacts.getSkype(), dto.skype());
        assertEquals(contacts.getLinkedin(), dto.linkedin());
        assertEquals(contacts.getPortfolio(), dto.portfolio());
    }

    @Test
    void toEntity_shouldMapAllFields() {
        ContactsRequestDto requestDto =
                ContactsTestData.createContactsRequestDto().build();
        PhoneCode phoneCode = ContactsTestData.getPhoneCode();
        Long id = 123L;

        Contacts entity = contactsMapper.toEntity(requestDto, phoneCode, id);

        assertNotNull(entity);
        assertEquals(id, entity.getId());
        assertEquals(phoneCode, entity.getPhoneCode());
        assertEquals(requestDto.phoneNumber(), entity.getPhoneNumber());
        assertEquals(requestDto.email(), entity.getEmail());
        assertEquals(requestDto.skype(), entity.getSkype());
        assertEquals(requestDto.linkedin(), entity.getLinkedin());
        assertEquals(requestDto.portfolio(), entity.getPortfolio());
    }

    @Test
    void updateEntityFromDto_shouldUpdateAllFields() {
        ContactsRequestDto requestDto =
                ContactsTestData.createContactsRequestDto().build();
        Contacts entity = ContactsTestData.createContacts().withId(123L).build(); // существующий id
        PhoneCode newPhoneCode = new PhoneCode();
        newPhoneCode.setId(99L);
        newPhoneCode.setCode(999);

        contactsMapper.updateEntityFromDto(requestDto, entity, newPhoneCode);

        assertEquals(123L, entity.getId());

        assertEquals(newPhoneCode, entity.getPhoneCode());
        assertEquals(requestDto.phoneNumber(), entity.getPhoneNumber());
        assertEquals(requestDto.email(), entity.getEmail());
        assertEquals(requestDto.skype(), entity.getSkype());
        assertEquals(requestDto.linkedin(), entity.getLinkedin());
        assertEquals(requestDto.portfolio(), entity.getPortfolio());
    }
}
