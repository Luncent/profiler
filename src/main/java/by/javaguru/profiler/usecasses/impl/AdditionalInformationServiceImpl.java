package by.javaguru.profiler.usecasses.impl;

import static java.lang.String.format;

import by.javaguru.profiler.api.exception.AdditionalInformationExistsException;
import by.javaguru.profiler.api.exception.AdditionalInformationNotFoundException;
import by.javaguru.profiler.api.exception.CurriculumVitaeNotFoundException;
import by.javaguru.profiler.persistence.model.AdditionalInformation;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.repository.AdditionalInformationRepository;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.usecasses.AdditionalInformationService;
import by.javaguru.profiler.usecasses.dto.AdditionalInformationDto;
import by.javaguru.profiler.usecasses.mapper.AdditionalInformationMapper;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdditionalInformationServiceImpl implements AdditionalInformationService {

    private static final String ADDITIONAL_INFO_NOT_FOUND_MSG = "AdditionalInformation for cv %s not found";
    private static final String CURRICULUM_VITAE_NOT_FOUND_MSG = "CV with uuid %s not found";

    private final AdditionalInformationRepository additionalInformationRepository;
    private final CurriculumVitaeRepository curriculumVitaeRepository;
    private final AdditionalInformationMapper additionalInformationMapper;

    @Override
    @Transactional
    public AdditionalInformationDto save(AdditionalInformationDto request, String cvUuid) {
        CurriculumVitae curriculumVitae = findCvByUuid(cvUuid);
        checkAdditionalInfoExistence(curriculumVitae);
        AdditionalInformation additionalInformation = additionalInformationMapper.mapToEntity(request);
        additionalInformation.setId(curriculumVitae.getId());
        additionalInformationRepository.save(additionalInformation);
        return additionalInformationMapper.mapToResponse(additionalInformation);
    }

    private CurriculumVitae findCvByUuid(String cvUuid) {
        return Optional.ofNullable(curriculumVitaeRepository.getWithAdditionalInformationByUuid(cvUuid))
                .orElseThrow(
                        () -> new CurriculumVitaeNotFoundException(format(CURRICULUM_VITAE_NOT_FOUND_MSG, cvUuid)));
    }

    private void checkAdditionalInfoExistence(CurriculumVitae curriculumVitae) {
        if (curriculumVitae.getAdditionalInformation() != null)
            throw new AdditionalInformationExistsException("Additional Information already exists");
    }

    @Override
    @Transactional
    public AdditionalInformationDto update(AdditionalInformationDto request, String cvUuid) {
        AdditionalInformation additionalInformation = findEntityByCvUuid(cvUuid);
        additionalInformationMapper.updateFromRequest(additionalInformation, request);
        additionalInformationRepository.save(additionalInformation);
        return additionalInformationMapper.mapToResponse(additionalInformation);
    }

    @Override
    public AdditionalInformationDto findByCvUuid(String cvUuid) {
        AdditionalInformation additionalInformation = findEntityByCvUuid(cvUuid);
        return additionalInformationMapper.mapToResponse(additionalInformation);
    }

    @Override
    @Transactional
    public void deleteByCvUuid(String cvUuid) {
        additionalInformationRepository.deleteByCvUuid(cvUuid);
    }

    private AdditionalInformation findEntityByCvUuid(String cvUuid) {
        return additionalInformationRepository
                .findByCvUuid(cvUuid)
                .orElseThrow(() ->
                        new AdditionalInformationNotFoundException(format(ADDITIONAL_INFO_NOT_FOUND_MSG, cvUuid)));
    }
}
