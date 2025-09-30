package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.api.exception.AdditionalInformationExistsException;
import by.javaguru.profiler.api.exception.AdditionalInformationNotFoundException;
import by.javaguru.profiler.usecasses.AdditionalInformationService;
import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.dto.AdditionalInformationDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static by.javaguru.profiler.util.AdditionalInformationTestData.CV_ADDITIONAL_INFO_URL_TEMPLATE;
import static by.javaguru.profiler.util.AdditionalInformationTestData.createNotValidAdditionalInformationDto;
import static by.javaguru.profiler.util.AdditionalInformationTestData.createValidAdditionalInformationDto;
import static by.javaguru.profiler.util.CurriculumVitaeTestData.CV_UUID;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = AdditionalInformationApiController.class)
@AutoConfigureMockMvc
public class AdditionalInformationAPIControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AdditionalInformationService additionalInformationService;

    @MockBean
    private CurriculumVitaeService curriculumVitaeService;

    @Test
    void shouldReturn400WhenSaveAndRequestHasIncorrectData() throws Exception {
        AdditionalInformationDto dto = createNotValidAdditionalInformationDto();

        mockMvc.perform(post(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andDo(print())
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturn404WhenSaveAndCVNotFound() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();
        doReturn(false).when(curriculumVitaeService).isCurriculumVitaeExists(CV_UUID);

        mockMvc.perform(post(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andDo(print())
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn409WhenSaveAndInformationAlreadyExists() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();

        doReturn(true).when(curriculumVitaeService).isCurriculumVitaeExists(CV_UUID);
        doThrow(AdditionalInformationExistsException.class).when(additionalInformationService).save(dto, CV_UUID);

        mockMvc.perform(post(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andDo(print())
                .andExpect(status().isConflict());
    }

    @Test
    void shouldReturn201WhenSaveSuccessful() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();

        doReturn(true).when(curriculumVitaeService).isCurriculumVitaeExists(CV_UUID);
        doReturn(dto).when(additionalInformationService).save(dto, CV_UUID);

        mockMvc.perform(post(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    @Test
    void shouldReturn400WhenUpdateAndRequestHasIncorrectData() throws Exception {
        AdditionalInformationDto dto = createNotValidAdditionalInformationDto();

        mockMvc.perform(put(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andDo(print())
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturn404WhenUpdateAndCVNotFound() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();
        doReturn(false).when(curriculumVitaeService).isCurriculumVitaeExists(CV_UUID);

        mockMvc.perform(put(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andDo(print())
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn204WhenUpdateAndAdditionalInfoNotSavedBefore() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();

        doReturn(true).when(curriculumVitaeService).isCurriculumVitaeExists(CV_UUID);
        doThrow(AdditionalInformationNotFoundException.class).when(additionalInformationService).update(dto, CV_UUID);

        mockMvc.perform(put(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andDo(print())
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn200WhenUpdateSuccessful() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();

        doReturn(true).when(curriculumVitaeService).isCurriculumVitaeExists(CV_UUID);
        doReturn(dto).when(additionalInformationService).update(dto, CV_UUID);

        mockMvc.perform(put(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andDo(print())
                .andExpect(status().isOk());
    }


    @Test
    void shouldReturn404WhenGetAndCVNotFound() throws Exception {
        doReturn(false).when(curriculumVitaeService).isCurriculumVitaeExists(CV_UUID);

        mockMvc.perform(get(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn204WhenGetAndAdditionalInfoNotSavedBefore() throws Exception {
        doReturn(true).when(curriculumVitaeService).isCurriculumVitaeExists(CV_UUID);
        doThrow(AdditionalInformationNotFoundException.class).when(additionalInformationService).findByCvUuid(CV_UUID);

        mockMvc.perform(get(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn200WhenGetSuccessful() throws Exception {
        AdditionalInformationDto dto = createValidAdditionalInformationDto();

        doReturn(true).when(curriculumVitaeService).isCurriculumVitaeExists(CV_UUID);
        doReturn(dto).when(additionalInformationService).findByCvUuid(CV_UUID);

        mockMvc.perform(get(CV_ADDITIONAL_INFO_URL_TEMPLATE)
                        .contentType(APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk());
    }

}
