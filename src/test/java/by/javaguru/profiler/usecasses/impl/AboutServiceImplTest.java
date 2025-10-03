package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.api.exception.AboutNotFoundException;
import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.persistence.model.About;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.repository.AboutRepository;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import by.javaguru.profiler.usecasses.mapper.AboutMapper;
import by.javaguru.profiler.util.AboutTestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AboutServiceImplTest {

    @Mock
    private CurriculumVitaeRepository curriculumVitaeRepository;

    @Mock
    private AboutRepository aboutRepository;

    @Mock
    private AboutMapper aboutMapper;

    @InjectMocks
    private AboutServiceImpl aboutService;

    private AboutRequestDto requestDto;
    private AboutResponseDto responseDto;
    private CurriculumVitae cv;
    private About about;
    private String uuid;


    @BeforeEach
    void setUp() {
        requestDto = AboutTestData.createAboutRequestDto().build();
        responseDto = AboutTestData.createAboutResponseDto().build();
        about = AboutTestData.createAbout().build();
        cv = new CurriculumVitae();
        cv.setId(1L);
        uuid =  AboutTestData.CV_UUID;
    }

    @Test
    void shouldSaveAbout() {
        when(curriculumVitaeRepository.findIdByCVUuid(uuid)).thenReturn(cv.getId());
        when(aboutRepository.existsById(cv.getId())).thenReturn(false);
        when(aboutRepository.save(about)).thenReturn(about);
        when(aboutMapper.fromDtoToEntity(requestDto)).thenReturn(
                AboutTestData.createAbout()
                        .withId(null)
                        .build());
        when(aboutMapper.fromEntityToDto(about)).thenReturn(responseDto);

        AboutResponseDto result = aboutService.save(requestDto, uuid);

        assertEquals(responseDto, result);
        verify(curriculumVitaeRepository).findIdByCVUuid(uuid);
        verify(aboutRepository).existsById(cv.getId());
        verify(aboutRepository).save(about);
        verify(aboutMapper).fromDtoToEntity(requestDto);
        verify(aboutMapper).fromEntityToDto(about);
    }

    @Test
    void shouldGetAboutByCvUuid() {
        when(curriculumVitaeRepository.findIdByCVUuid(uuid)).thenReturn(cv.getId());
        when(aboutRepository.findById(cv.getId())).thenReturn(Optional.of(about));
        when(aboutMapper.fromEntityToDto(about)).thenReturn(responseDto);

        AboutResponseDto result = aboutService.getAboutByCvUuid(uuid);

        assertEquals(responseDto, result);
        verify(curriculumVitaeRepository).findIdByCVUuid(uuid);
        verify(aboutRepository).findById(cv.getId());
        verify(aboutMapper).fromEntityToDto(about);
    }

    @Test
    void shouldUpdateAbout() {
        AboutRequestDto updateRequest = AboutTestData.createAboutRequestDto()
                .withDescription("Updated description")
                .build();
        AboutResponseDto updatedResponse = AboutTestData.createAboutResponseDto()
                .withDescription("Updated description")
                .build();

        when(curriculumVitaeRepository.findIdByCVUuid(uuid)).thenReturn(cv.getId());
        when(aboutRepository.findById(cv.getId())).thenReturn(Optional.of(about));
        when(aboutRepository.save(about)).thenReturn(about);
        when(aboutMapper.fromEntityToDto(about)).thenReturn(updatedResponse);

        AboutResponseDto result = aboutService.update(updateRequest, uuid);

        assertEquals(updatedResponse, result);
        verify(curriculumVitaeRepository).findIdByCVUuid(uuid);
        verify(aboutRepository).findById(cv.getId());
        verify(aboutRepository).save(about);
        verify(aboutMapper).fromEntityToDto(about);
    }

    @Test
    void shouldDeleteAboutByCvUuid() {
        when(curriculumVitaeRepository.findIdByCVUuid(uuid)).thenReturn(cv.getId());
        when(aboutRepository.existsById(cv.getId())).thenReturn(true);

        aboutService.deleteAboutByCvUuid(uuid);

        verify(curriculumVitaeRepository).findIdByCVUuid(uuid);
        verify(aboutRepository).existsById(cv.getId());
        verify(aboutRepository).deleteById(cv.getId());
    }

    @Test
    void shouldThrowExceptionWhenSaveAlreadyHasAbout() {
        when(curriculumVitaeRepository.findIdByCVUuid(uuid)).thenReturn(cv.getId());
        when(aboutRepository.existsById(cv.getId())).thenReturn(true);

        BadRequestException exception = assertThrows(BadRequestException.class,
                () -> aboutService.save(requestDto, uuid));

        assertEquals(String.format("The cv %s already has a about", uuid),
                exception.getMessage());
        verify(curriculumVitaeRepository).findIdByCVUuid(uuid);
        verify(aboutRepository).existsById(cv.getId());
        verify(aboutRepository, never()).save(any());
        verify(aboutMapper, never()).fromDtoToEntity(any());
        verify(aboutMapper, never()).fromEntityToDto(any());
    }

    @Test
    void shouldThrowExceptionWhenGetAboutNotFound() {
        when(curriculumVitaeRepository.findIdByCVUuid(uuid)).thenReturn(cv.getId());
        when(aboutRepository.findById(cv.getId())).thenReturn(Optional.empty());

        AboutNotFoundException exception = assertThrows(AboutNotFoundException.class,
                () -> aboutService.getAboutByCvUuid(uuid));

        assertEquals("About not found for CV ID: " + cv.getId(), exception.getMessage());
        verify(curriculumVitaeRepository).findIdByCVUuid(uuid);
        verify(aboutRepository).findById(cv.getId());
        verify(aboutMapper, never()).fromEntityToDto(any());
    }

    @Test
    void shouldThrowExceptionWhenUpdateAboutNotFound() {
        when(curriculumVitaeRepository.findIdByCVUuid(uuid)).thenReturn(cv.getId());
        when(aboutRepository.findById(cv.getId())).thenReturn(Optional.empty());

        AboutNotFoundException exception = assertThrows(AboutNotFoundException.class,
                () -> aboutService.update(requestDto, uuid));

        assertEquals("About not found for CV ID: " + cv.getId(), exception.getMessage());
        verify(curriculumVitaeRepository).findIdByCVUuid(uuid);
        verify(aboutRepository).findById(cv.getId());
        verify(aboutRepository, never()).save(any());
        verify(aboutMapper, never()).fromEntityToDto(any());
    }

    @Test
    void shouldThrowExceptionWhenDeleteAboutNotFound() {
        when(curriculumVitaeRepository.findIdByCVUuid(uuid)).thenReturn(cv.getId());
        when(aboutRepository.existsById(cv.getId())).thenReturn(false);

        AboutNotFoundException exception = assertThrows(AboutNotFoundException.class,
                () -> aboutService.deleteAboutByCvUuid(uuid));

        assertEquals(String.format("The cv %s has no about", uuid), exception.getMessage());
        verify(curriculumVitaeRepository).findIdByCVUuid(uuid);
        verify(aboutRepository).existsById(cv.getId());
        verify(aboutRepository, never()).deleteById(any());
    }
}
