package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.api.exception.AboutNotFoundException;
import by.javaguru.profiler.api.exception.BadRequestException;
import by.javaguru.profiler.persistence.model.About;
import by.javaguru.profiler.persistence.repository.AboutRepository;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.usecasses.AboutService;
import by.javaguru.profiler.usecasses.dto.*;
import by.javaguru.profiler.usecasses.mapper.AboutMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AboutServiceImpl implements AboutService {

    private final AboutRepository aboutRepository;
    private final CurriculumVitaeRepository curriculumVitaeRepository;
    private final AboutMapper aboutMapper;

    @Override
    @Transactional
    public AboutResponseDto save(AboutRequestDto aboutRequestDto, String cvUuid) {
        Long cvId = curriculumVitaeRepository.findIdByCVUuid(cvUuid);
        if (aboutRepository.existsById(cvId)) {
            throw new BadRequestException(String.format("The cv %s already has a about", cvUuid));
        }
        About about = aboutMapper.fromDtoToEntity(aboutRequestDto);
        about.setId(cvId);
        about = aboutRepository.save(about);
        return aboutMapper.fromEntityToDto(about);
    }

    @Override
    @Transactional(readOnly = true)
    public AboutResponseDto getAboutByCvUuid(String cvUuid) {
        Long cvId = curriculumVitaeRepository.findIdByCVUuid(cvUuid);
        About about = aboutRepository
                .findById(cvId)
                .orElseThrow(() -> new AboutNotFoundException("About not found for CV ID: " + cvId));
        return aboutMapper.fromEntityToDto(about);
    }

    @Override
    @Transactional
    public AboutResponseDto update(AboutRequestDto request, String cvUuid) {
        Long cvId = curriculumVitaeRepository.findIdByCVUuid(cvUuid);
        About about = aboutRepository
                .findById(cvId)
                .orElseThrow(() -> new AboutNotFoundException("About not found for CV ID: " + cvId));
        about.setDescription(request.description());
        about.setSelfPresentation(request.selfPresentation());
        About updated = aboutRepository.save(about);
        return aboutMapper.fromEntityToDto(updated);
    }

    @Override
    @Transactional
    public void deleteAboutByCvUuid(String cvUuid) {
        Long cvId = curriculumVitaeRepository.findIdByCVUuid(cvUuid);
        if (!aboutRepository.existsById(cvId)) {
            throw new AboutNotFoundException(String.format("The cv %s has no about", cvUuid));
        }
        aboutRepository.deleteById(cvId);
    }
}
