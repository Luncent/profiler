package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.api.exception.AboutNotFoundException;
import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.usecasses.AboutService;
import by.javaguru.profiler.usecasses.CurriculumVitaeService;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import by.javaguru.profiler.util.AboutTestData;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static by.javaguru.profiler.util.AboutTestData.ABOUT_URL_TEMPLATE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = AboutApiController.class)
@AutoConfigureMockMvc(addFilters = false)
class AboutApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AboutService aboutService;

    @MockBean
    private CurriculumVitaeService curriculumVitaeService;

    @Autowired
    private ObjectMapper objectMapper;

    private AboutRequestDto requestDto;
    private AboutResponseDto responseDto;
    private String uuid;

    @BeforeEach
    void setUp() {
        requestDto = AboutTestData.createAboutRequestDto().build();
        responseDto = AboutTestData.createAboutResponseDto().build();
        uuid = AboutTestData.CV_UUID;
    }

    @Test
    void shouldReturn201AndJsonWhenSaveAbout() throws Exception {
        Mockito.when(aboutService.save(any(), eq(uuid))).thenReturn(responseDto);
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);

        MvcResult mvcResult = mockMvc.perform(post(ABOUT_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn();

        verify(aboutService).save(any(), eq(uuid));
        String expectedJson = objectMapper.writeValueAsString(requestDto);
        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldReturn200AndJsonWhenGetAbout() throws Exception {
        Mockito.when(aboutService.getAboutByCvUuid(uuid)).thenReturn(responseDto);
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);

        MvcResult mvcResult = mockMvc.perform(get(ABOUT_URL_TEMPLATE, uuid).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn();

        verify(aboutService).getAboutByCvUuid(eq(uuid));
        String expectedJson = objectMapper.writeValueAsString(requestDto);
        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldReturn200AndJsonWhenUpdateAbout() throws Exception {
        Mockito.when(aboutService.update(any(), eq(uuid))).thenReturn(responseDto);
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);

        MvcResult mvcResult = mockMvc.perform(put(ABOUT_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn();

        verify(aboutService).update(any(), eq(uuid));
        String expectedJson = objectMapper.writeValueAsString(requestDto);
        String resultJson = mvcResult.getResponse().getContentAsString();
        assertEquals(expectedJson, resultJson);
    }

    @Test
    void shouldReturn204whenDeleteAbout() throws Exception {

        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);

        mockMvc.perform(delete(ABOUT_URL_TEMPLATE, uuid)).andExpect(status().isNoContent());

        verify(aboutService).deleteAboutByCvUuid(eq(uuid));
    }

    @Test
    void shouldReturn400WhenSaveAboutExists() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        doThrow(new BadRequestException("About already exists."))
                .when(aboutService)
                .save(any(), eq(uuid));

        mockMvc.perform(post(ABOUT_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturn404WhenAboutSaveCvNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(false);

        mockMvc.perform(post(ABOUT_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isNotFound());

        verify(aboutService, never()).save(any(), any());
    }

    @Test
    void shouldReturn204WhenUpdateAboutNoExists() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);
        doThrow(new AboutNotFoundException("About not found"))
                .when(aboutService)
                .update(any(), eq(uuid));

        mockMvc.perform(put(ABOUT_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn404WhenAboutUpdateCvNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(false);

        mockMvc.perform(put(ABOUT_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isNotFound());

        verify(aboutService, never()).update(any(), any());
    }

    @Test
    void shouldReturn400AWhenUpdateWithInvalidAbout() throws Exception {
        AboutRequestDto invalidRequestDto = AboutTestData.createAboutRequestDto()
                .withDescription("?".repeat(500))
                .build();

        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);

        mockMvc.perform(put(AboutTestData.ABOUT_URL_TEMPLATE, uuid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequestDto)))
                .andExpect(status().isBadRequest());

        verify(aboutService, never()).update(any(), any());
    }

    @Test
    void shouldReturn204WhenGetAboutNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(true);

        doThrow(new AboutNotFoundException("About not found"))
                .when(aboutService)
                .getAboutByCvUuid(eq(uuid));

        mockMvc.perform(get(ABOUT_URL_TEMPLATE, uuid)).andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn404WhenDeleteAboutCvNotFound() throws Exception {
        when(curriculumVitaeService.isCurriculumVitaeExists(uuid)).thenReturn(false);

        mockMvc.perform(delete(ABOUT_URL_TEMPLATE, uuid)).andExpect(status().isNotFound());

        verify(aboutService, never()).deleteAboutByCvUuid(any());
    }
}
