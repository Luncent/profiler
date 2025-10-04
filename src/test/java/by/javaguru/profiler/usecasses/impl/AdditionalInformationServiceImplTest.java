package by.javaguru.profiler.usecasses.impl;

import static by.javaguru.profiler.util.AdditionalInformationTestData.createValidAdditionalInformationDto;
import static by.javaguru.profiler.util.CurriculumVitaeTestData.CV_UUID;
import static by.javaguru.profiler.util.CurriculumVitaeTestData.getValidCurriculumVitae;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;

import by.javaguru.profiler.api.exception.AdditionalInformationExistsException;
import by.javaguru.profiler.api.exception.CurriculumVitaeNotFoundException;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.repository.AdditionalInformationRepository;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.usecasses.dto.AdditionalInformationDto;
import by.javaguru.profiler.usecasses.mapper.AdditionalInformationMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class AdditionalInformationServiceImplTest {

    @Spy
    private AdditionalInformationMapper mapper;

    @Mock
    private CurriculumVitaeRepository curriculumVitaeRepository;

    @Mock
    private AdditionalInformationRepository additionalInformationRepository;

    @InjectMocks
    private AdditionalInformationServiceImpl additionalInformationService;

    @Test
    void saveAdditionalInfoWhenItAlreadyExistsLeadsToExistsException() {
        CurriculumVitae cvWithAdditionalInfo = getValidCurriculumVitae();
        doReturn(cvWithAdditionalInfo).when(curriculumVitaeRepository).getWithAdditionalInformationByUuid(any());
        AdditionalInformationDto dummyAdditionalInformationDto = createValidAdditionalInformationDto();

        assertThrows(
                AdditionalInformationExistsException.class,
                () -> additionalInformationService.save(dummyAdditionalInformationDto, CV_UUID));
    }

    @Test
    void saveAdditionalInfoWhenCVDoesNotExistLeadsToCvNotFoundException() {
        doReturn(null).when(curriculumVitaeRepository).getWithAdditionalInformationByUuid(any());

        AdditionalInformationDto dummyAdditionalInformationDto = createValidAdditionalInformationDto();
        assertThrows(
                CurriculumVitaeNotFoundException.class,
                () -> additionalInformationService.save(dummyAdditionalInformationDto, CV_UUID));
    }
}
