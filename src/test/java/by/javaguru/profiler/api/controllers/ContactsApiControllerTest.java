package by.javaguru.profiler.api.controllers;

import static by.javaguru.profiler.util.ContactsTestData.CONTACTS_URL_TEMPLATE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import by.javaguru.profiler.MockMvcTest;
import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.api.exception.ContactsNotFoundException;
import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.PhoneCodeService;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import by.javaguru.profiler.usecasses.impl.ContactsServiceImpl;
import by.javaguru.profiler.util.ContactsTestData;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@MockMvcTest
class ContactsApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ContactsServiceImpl contactsService;

    @Autowired
    private CurriculumVitaeService curriculumVitaeService;

    @Autowired
    private PhoneCodeService phoneCodeService;

    private ContactsRequestDto requestDto;
    private ContactsResponseDto responseDto;
    private String uuid;

    @BeforeEach
    void setUp() {
        requestDto = ContactsTestData.createContactsRequestDto().build();
        responseDto = ContactsTestData.createContactsResponseDto().build();
        uuid = ContactsTestData.CV_UUID;
    }

    @Test
    void shouldReturn201whenSaveContacts() throws Exception {

        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        when(phoneCodeService.isPhoneCodeExist(ContactsTestData.PHONE_CODE_ID)).thenReturn(true);

        Mockito.when(contactsService.saveContacts(any(), eq(uuid))).thenReturn(responseDto);

        MvcResult mvcResult = mockMvc.perform(post(CONTACTS_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andReturn();

        verify(contactsService).saveContacts(any(), eq(uuid));

        String expectedJson = objectMapper.writeValueAsString(responseDto);
        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldReturn400WhenSaveContactsExists() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        when(phoneCodeService.isPhoneCodeExist(ContactsTestData.PHONE_CODE_ID)).thenReturn(true);

        doThrow(new BadRequestException("Contact already exists."))
                .when(contactsService)
                .saveContacts(any(), eq(uuid));

        mockMvc.perform(post(CONTACTS_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturn400WhenSaveContactsWithInvalidData() throws Exception {

        ContactsRequestDto invalidRequestDto = ContactsTestData.createContactsRequestDto()
                .withPhoneNumber("123456789012345678901234567890")
                .build();

        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        when(phoneCodeService.isPhoneCodeExist(ContactsTestData.PHONE_CODE_ID)).thenReturn(true);

        mockMvc.perform(post(ContactsTestData.CONTACTS_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequestDto)))
                .andExpect(status().isBadRequest());

        verify(contactsService, never()).saveContacts(any(), any());
    }

    @Test
    void shouldReturn404WhenSaveContactsCvNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(false);
        when(phoneCodeService.isPhoneCodeExist(ContactsTestData.PHONE_CODE_ID)).thenReturn(true);

        mockMvc.perform(post(CONTACTS_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isNotFound());

        verify(contactsService, never()).saveContacts(any(), any());
    }

    @Test
    void shouldReturn200whenUpdateContacts() throws Exception {

        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        when(phoneCodeService.isPhoneCodeExist(ContactsTestData.PHONE_CODE_ID)).thenReturn(true);

        Mockito.when(contactsService.updateContacts(any(), eq(uuid))).thenReturn(responseDto);

        MvcResult mvcResult = mockMvc.perform(put(CONTACTS_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andReturn();

        verify(contactsService).updateContacts(any(), eq(uuid));

        String expectedJson = objectMapper.writeValueAsString(responseDto);
        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldReturn204WhenUpdateContactsNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        when(phoneCodeService.isPhoneCodeExist(ContactsTestData.PHONE_CODE_ID)).thenReturn(true);

        doThrow(new ContactsNotFoundException("Contacts not found"))
                .when(contactsService)
                .updateContacts(any(), eq(uuid));

        mockMvc.perform(put(CONTACTS_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn400WhenUpdateContactsWithInvalidData() throws Exception {

        ContactsRequestDto invalidRequestDto = ContactsTestData.createContactsRequestDto()
                .withPhoneNumber("123456789012345678901234567890")
                .build();

        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        when(phoneCodeService.isPhoneCodeExist(ContactsTestData.PHONE_CODE_ID)).thenReturn(true);

        mockMvc.perform(put(ContactsTestData.CONTACTS_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequestDto)))
                .andExpect(status().isBadRequest());

        verify(contactsService, never()).updateContacts(any(), any());
    }

    @Test
    void shouldReturn404WhenUpdateContactsCvNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(false);
        when(phoneCodeService.isPhoneCodeExist(ContactsTestData.PHONE_CODE_ID)).thenReturn(true);

        mockMvc.perform(put(CONTACTS_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isNotFound());

        verify(contactsService, never()).updateContacts(any(), any());
    }

    @Test
    void shouldReturn200whenGetContacts() throws Exception {

        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        Mockito.when(contactsService.getContacts(eq(uuid))).thenReturn(responseDto);

        MvcResult mvcResult = mockMvc.perform(get(CONTACTS_URL_TEMPLATE, uuid).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        verify(contactsService).getContacts(eq(uuid));
        String expectedJson = objectMapper.writeValueAsString(responseDto);
        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldReturn204WhenGetContactsNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        doThrow(new ContactsNotFoundException("Contacts not found"))
                .when(contactsService)
                .getContacts(eq(uuid));

        mockMvc.perform(get(CONTACTS_URL_TEMPLATE, uuid)).andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn404WhenGetContactsCvNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(false);

        mockMvc.perform(get(CONTACTS_URL_TEMPLATE, uuid)).andExpect(status().isNotFound());

        verify(contactsService, never()).getContacts(any());
    }

    @Test
    void shouldReturn204whenDeleteContacts() throws Exception {

        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);

        mockMvc.perform(delete(CONTACTS_URL_TEMPLATE, uuid)).andExpect(status().isNoContent());

        verify(contactsService).deleteContacts(eq(uuid));
    }

    @Test
    void shouldReturn404WhenDeleteContactsCvNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(false);

        mockMvc.perform(delete(CONTACTS_URL_TEMPLATE, uuid)).andExpect(status().isNotFound());

        verify(contactsService, never()).deleteContacts(any());
    }
}
