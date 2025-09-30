package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.MysqlSQLTestContainerExtension;
import by.javaguru.profiler.api.exception.ErrorResponse;
import by.javaguru.profiler.usecasses.dto.AdditionalInformationDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;

import static by.javaguru.profiler.util.AdditionalInformationTestData.CV_ADDITIONAL_INFO_URL_TEMPLATE;
import static by.javaguru.profiler.util.AdditionalInformationTestData.createNotValidAdditionalInformationDto;
import static by.javaguru.profiler.util.AdditionalInformationTestData.createValidAdditionalInformationDto;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.context.jdbc.Sql.ExecutionPhase.AFTER_TEST_METHOD;
import static org.springframework.test.context.jdbc.Sql.ExecutionPhase.BEFORE_TEST_METHOD;

@ExtendWith({MysqlSQLTestContainerExtension.class})
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AdditionalInformationAPIControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturn400AndJsonContentTypeWhenCreateRequestIsNotValid() {
        AdditionalInformationDto invalidDto = createNotValidAdditionalInformationDto();
        HttpEntity<AdditionalInformationDto> invalidHttpRequest = new HttpEntity<>(invalidDto);

        ResponseEntity<String> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.POST,
                invalidHttpRequest, String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);
    }

    @Test
    void shouldReturn404AndJsonContentTypeWhenCreateAndCvNotFound() {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();
        HttpEntity<AdditionalInformationDto> httpRequest = new HttpEntity<>(dto);

        ResponseEntity<ErrorResponse> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.POST,
                httpRequest, ErrorResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/add_additional_information_data.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_cvs_with_additional_info_data.sql", executionPhase = AFTER_TEST_METHOD)
    })
    void shouldReturn409AndJsonContentTypeWhenCreateAndInfoAlreadyExists() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();
        HttpEntity<AdditionalInformationDto> httpRequest = new HttpEntity<>(dto);

        ResponseEntity<ErrorResponse> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.POST,
                httpRequest, ErrorResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_cvs_with_additional_info_data.sql", executionPhase = AFTER_TEST_METHOD)
    })
    void shouldReturn201AndJsonContentTypeAndResponseAsExpectedWhenCreateSuccessful() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();
        HttpEntity<AdditionalInformationDto> httpRequest = new HttpEntity<>(dto);

        ResponseEntity<AdditionalInformationDto> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.POST,
                httpRequest, AdditionalInformationDto.class);

        String expectedJson = objectMapper.writeValueAsString(dto);
        String actualJson = objectMapper.writeValueAsString(response.getBody());

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);
        assertThat(actualJson).isEqualTo(expectedJson);
    }

    @Test
    void shouldReturn400AndJsonContentTypeWhenUpdateRequestIsNotValid() {
        AdditionalInformationDto invalidDto = createNotValidAdditionalInformationDto();
        HttpEntity<AdditionalInformationDto> invalidHttpRequest = new HttpEntity<>(invalidDto);

        ResponseEntity<String> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.PUT,
                invalidHttpRequest, String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);
    }

    @Test
    void shouldReturn404AndJsonContentTypeWhenUpdateAndCvNotFound() {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();
        HttpEntity<AdditionalInformationDto> httpRequest = new HttpEntity<>(dto);

        ResponseEntity<ErrorResponse> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.PUT,
                httpRequest, ErrorResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_cvs_with_additional_info_data.sql", executionPhase = AFTER_TEST_METHOD)
    })
    void shouldReturn204AndResponseHasNoContentWhenUpdateUnsavedInfo(){
        AdditionalInformationDto dto = createValidAdditionalInformationDto();
        HttpEntity<AdditionalInformationDto> httpRequest = new HttpEntity<>(dto);

        ResponseEntity<AdditionalInformationDto> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.PUT,
                httpRequest, AdditionalInformationDto.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        assertThat(response.getBody()).isNull();
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/add_additional_information_data.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_cvs_with_additional_info_data.sql", executionPhase = AFTER_TEST_METHOD)
    })
    void shouldReturn200AndJsonContentTypeAndResponseAsExpectedWhenUpdateSuccessful() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();
        HttpEntity<AdditionalInformationDto> httpRequest = new HttpEntity<>(dto);

        ResponseEntity<AdditionalInformationDto> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.PUT,
                httpRequest, AdditionalInformationDto.class);

        String expectedJson = objectMapper.writeValueAsString(dto);
        String actualJson = objectMapper.writeValueAsString(response.getBody());

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(actualJson).isEqualTo(expectedJson);
    }

    @Test
    void shouldReturn404AndJsonContentTypeWhenGetAndCvNotFound() {
        ResponseEntity<ErrorResponse> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.GET,
                null, ErrorResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_cvs_with_additional_info_data.sql", executionPhase = AFTER_TEST_METHOD)
    })
    void shouldReturn204AndResponseHasNoContentWhenGetUnsavedInfo(){
        ResponseEntity<AdditionalInformationDto> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.GET,
                null, AdditionalInformationDto.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        assertThat(response.getBody()).isNull();
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/add_additional_information_data.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_cvs_with_additional_info_data.sql", executionPhase = AFTER_TEST_METHOD)
    })
    void shouldReturn200AndJsonContentTypeAndResponseAsExpectedWhenGetSuccessful(){
        ResponseEntity<AdditionalInformationDto> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.GET,
                null, AdditionalInformationDto.class);

        AdditionalInformationDto responseAdditionalInfo = response.getBody();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);
        assertThat(responseAdditionalInfo.additionalInfo()).isEqualTo("additional information");
        assertThat(responseAdditionalInfo.awards().size()).isEqualTo(2);
    }

    @Test
    void shouldReturn404AndJsonContentTypeWhenDeleteAndCvNotFound() {
        ResponseEntity<ErrorResponse> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.DELETE,
                null, ErrorResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getHeaders().getContentType()).isEqualTo(MediaType.APPLICATION_JSON);
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "classpath:testdata/add_cvs.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/add_additional_information_data.sql", executionPhase = BEFORE_TEST_METHOD),
            @Sql(scripts = "classpath:testdata/clear_cvs_with_additional_info_data.sql", executionPhase = AFTER_TEST_METHOD)
    })
    void shouldReturn204AndResponseHasNoContentWhenDeleteSuccessful(){
        ResponseEntity<AdditionalInformationDto> response = restTemplate.exchange(
                CV_ADDITIONAL_INFO_URL_TEMPLATE, HttpMethod.DELETE,
                null, AdditionalInformationDto.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        assertThat(response.getBody()).isNull();
    }
}
