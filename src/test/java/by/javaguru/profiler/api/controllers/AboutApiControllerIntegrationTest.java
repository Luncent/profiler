package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import by.javaguru.profiler.util.AboutTestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;

import static by.javaguru.profiler.util.AboutTestData.ABOUT_URL_TEMPLATE;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(MysqlSQLTestContainerExtension.class)
class AboutApiControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    private AboutRequestDto requestDto;
    private AboutResponseDto responseDto;

    @BeforeEach
    void setUp() {
        requestDto = AboutTestData.createAboutRequestDto().build();
        responseDto = AboutTestData.createAboutResponseDto().build();
    }

    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(
                    scripts = "classpath:testdata/clear_about_test_data.sql",
                    executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn201AndJsonWhenSaveAbout() {
        HttpEntity<AboutRequestDto> requestDtoHttpEntity = new HttpEntity<>(requestDto);
        ResponseEntity<AboutResponseDto> responseEntity = restTemplate.exchange(ABOUT_URL_TEMPLATE,
                HttpMethod.POST, requestDtoHttpEntity, AboutResponseDto.class);

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());

        AboutResponseDto actualResponse = responseEntity.getBody();
        assertEquals(responseDto, actualResponse);
    }

    @Test
    void shouldReturn404WhenSaveAboutCvNotFound() {
        String urlWrong = String.format("/api/v1/cvs/%s/about", "777");
        ResponseEntity<String> responseEntity =
                restTemplate.postForEntity(urlWrong, requestDto, String.class);

        assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());
    }

    @SqlGroup({
            @Sql(
                    scripts = "classpath:testdata/add_about_test_data.sql",
                    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(
                    scripts = "classpath:testdata/clear_about_test_data.sql",
                    executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn200AndJsonWhenGetAbout() {
        ResponseEntity<AboutResponseDto> responseEntity = restTemplate.exchange(
                ABOUT_URL_TEMPLATE, HttpMethod.GET, null, AboutResponseDto.class);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());

        AboutResponseDto actualResponse = responseEntity.getBody();

        assertEquals(responseDto, actualResponse);
    }

    @SqlGroup({
            @Sql(
                    scripts = "classpath:testdata/add_about_test_data.sql",
                    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(
                    scripts = "classpath:testdata/clear_about_test_data.sql",
                    executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn200AndJsonWhenUpdateAbout() {
        AboutRequestDto newRequestDto = AboutTestData.createAboutRequestDto()
                .withDescription("New")
                .build();
        AboutResponseDto newResponseDto = AboutTestData.createAboutResponseDto()
                .withDescription("New")
                .build();
        HttpEntity<AboutRequestDto> requestDtoHttpEntity = new HttpEntity<>(newRequestDto);
        ResponseEntity<AboutResponseDto> responseEntity = restTemplate.exchange(ABOUT_URL_TEMPLATE,
                HttpMethod.PUT, requestDtoHttpEntity, AboutResponseDto.class);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, responseEntity.getHeaders().getContentType());

        AboutResponseDto actualResponse = responseEntity.getBody();
        assertEquals(newResponseDto, actualResponse);
    }

    @SqlGroup({
            @Sql(
                    scripts = "classpath:testdata/add_about_test_data.sql",
                    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
            @Sql(
                    scripts = "classpath:testdata/clear_about_test_data.sql",
                    executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    })
    @Test
    void shouldReturn204whenDeleteAbout() {
        ResponseEntity<Void> responseEntity = restTemplate.exchange(ABOUT_URL_TEMPLATE,
                HttpMethod.DELETE, null, Void.class);
        assertEquals(HttpStatus.NO_CONTENT, responseEntity.getStatusCode());
    }}
