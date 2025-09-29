package by.javaguru.profiler.api.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import by.javaguru.profiler.util.ContactsTestData;
import by.javaguru.profiler.util.CurriculumVitaeTestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
class ContactsApiControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    private String urlWithWrongCVUuid;
    private String uuid;
    private String url;
    private ContactsRequestDto requestDto;
    private ContactsResponseDto responseDto;

    @BeforeEach
    void setUp() {
        requestDto = ContactsTestData.createContactsRequestDto().build();
        responseDto = ContactsTestData.createContactsResponseDto().build();
        uuid = CurriculumVitaeTestData.CV_UUID;
        url = String.format("/api/v1/cvs/%s/contact", uuid);
        urlWithWrongCVUuid = String.format("/api/v1/cvs/%s/contact", "123");
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn200AndJsonContentTypeWhenGetContacts() {
        ResponseEntity<ContactsResponseDto> responseEntity =
                restTemplate.exchange(url, HttpMethod.GET, null, ContactsResponseDto.class);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());

        ContactsResponseDto actualResponse = responseEntity.getBody();
        assertNotNull(actualResponse);

        assertEquals(responseDto.phoneNumber(), actualResponse.phoneNumber());
        assertEquals(responseDto.email(), actualResponse.email());
        assertEquals(responseDto.skype(), actualResponse.skype());
        assertEquals(responseDto.linkedin(), actualResponse.linkedin());
        assertEquals(responseDto.portfolio(), actualResponse.portfolio());
    }

    @SqlGroup({
        @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn204AndJsonContentTypeWhenGetContactsNotFound() {
        ResponseEntity<ContactsResponseDto> responseEntity =
                restTemplate.exchange(url, HttpMethod.GET, null, ContactsResponseDto.class);

        assertEquals(HttpStatus.NO_CONTENT, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn404AndJsonContentTypeWhenGetContactsCvNotFound() {
        ResponseEntity<String> responseEntity =
                restTemplate.exchange(urlWithWrongCVUuid, HttpMethod.GET, null, String.class);

        assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn204whenDeleteContacts() {
        ResponseEntity<Void> responseEntity = restTemplate.exchange(url, HttpMethod.DELETE, null, Void.class);
        assertEquals(HttpStatus.NO_CONTENT, responseEntity.getStatusCode());
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn404WhenDeleteContactsCvNotFound() {
        ResponseEntity<String> responseEntity =
                restTemplate.exchange(urlWithWrongCVUuid, HttpMethod.DELETE, null, String.class);

        assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @SqlGroup({
        @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn201AndJsonContentTypeWhenSaveContactsSuccessfully() {

        HttpEntity<ContactsRequestDto> requestDtoHttpEntity = new HttpEntity<>(requestDto);
        ResponseEntity<ContactsResponseDto> responseEntity =
                restTemplate.exchange(url, HttpMethod.POST, requestDtoHttpEntity, ContactsResponseDto.class);

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());

        ContactsResponseDto actualResponse = responseEntity.getBody();
        assertNotNull(actualResponse);

        assertEquals(responseDto.phoneNumber(), actualResponse.phoneNumber());
        assertEquals(responseDto.email(), actualResponse.email());
        assertEquals(responseDto.skype(), actualResponse.skype());
        assertEquals(responseDto.linkedin(), actualResponse.linkedin());
        assertEquals(responseDto.portfolio(), actualResponse.portfolio());
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn400AndJsonContentTypeWhenSaveContactsWithInvalidData() {
        ContactsRequestDto invalidRequestDto =
                ContactsTestData.createContactsRequestDto().withEmail(null).build();

        ResponseEntity<String> responseEntity = restTemplate.postForEntity(url, invalidRequestDto, String.class);

        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn400AndJsonContentTypeWhenSaveContactsExists() {
        ResponseEntity<String> responseEntity = restTemplate.postForEntity(url, requestDto, String.class);

        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn404WhenSaveContactsCvNotFound() {
        ResponseEntity<String> responseEntity =
                restTemplate.postForEntity(urlWithWrongCVUuid, requestDto, String.class);

        assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn200AndJsonContentTypeWhenUpdateContacts() {

        HttpEntity<ContactsRequestDto> requestDtoHttpEntity = new HttpEntity<>(requestDto);
        ResponseEntity<ContactsResponseDto> responseEntity =
                restTemplate.exchange(url, HttpMethod.PUT, requestDtoHttpEntity, ContactsResponseDto.class);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());

        ContactsResponseDto actualResponse = responseEntity.getBody();
        assertNotNull(actualResponse);

        assertEquals(responseDto.phoneNumber(), actualResponse.phoneNumber());
        assertEquals(responseDto.email(), actualResponse.email());
        assertEquals(responseDto.skype(), actualResponse.skype());
        assertEquals(responseDto.linkedin(), actualResponse.linkedin());
        assertEquals(responseDto.portfolio(), actualResponse.portfolio());
    }

    @SqlGroup({
        @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn204AndJsonContentTypeWhenUpdateContactsNotFound() {
        HttpEntity<ContactsRequestDto> requestDtoHttpEntity = new HttpEntity<>(requestDto);
        ResponseEntity<ContactsResponseDto> responseEntity =
                restTemplate.exchange(url, HttpMethod.PUT, requestDtoHttpEntity, ContactsResponseDto.class);

        assertEquals(HttpStatus.NO_CONTENT, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn400AndJsonContentTypeWhenUpdateContactsWithInvalidData() {
        ContactsRequestDto invalidRequestDto =
                ContactsTestData.createContactsRequestDto().withEmail(null).build();
        HttpEntity<ContactsRequestDto> requestDtoHttpEntity = new HttpEntity<>(invalidRequestDto);
        ResponseEntity<ContactsResponseDto> responseEntity =
                restTemplate.exchange(url, HttpMethod.PUT, requestDtoHttpEntity, ContactsResponseDto.class);

        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @SqlGroup({
        @Sql(
                scripts = "classpath:testdata/add_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(
                scripts = "classpath:testdata/clear_contacts_test_data.sql",
                executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn404AndJsonContentTypeWhenUpdateContactsCvNotFound() {
        HttpEntity<ContactsRequestDto> requestDtoHttpEntity = new HttpEntity<>(requestDto);
        ResponseEntity<String> responseEntity =
                restTemplate.exchange(urlWithWrongCVUuid, HttpMethod.PUT, requestDtoHttpEntity, String.class);

        assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }
}
