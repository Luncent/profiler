package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.persistence.model.Course;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.model.MainEducation;
import by.javaguru.profiler.persistence.repository.CourseRepository;
import by.javaguru.profiler.persistence.repository.CurriculumVitaeRepository;
import by.javaguru.profiler.persistence.repository.MainEducationRepository;
import by.javaguru.profiler.usecasses.dto.CourseResponseDto;
import by.javaguru.profiler.usecasses.dto.EducationAndCoursesRequestDto;
import by.javaguru.profiler.usecasses.dto.EducationAndCoursesResponseDto;
import by.javaguru.profiler.usecasses.dto.MainEducationResponseDto;
import by.javaguru.profiler.usecasses.mapper.CourseMapper;
import by.javaguru.profiler.usecasses.mapper.MainEducationMapper;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EducationServiceImp {

    private final MainEducationRepository mainEducationRepository;
    private final CurriculumVitaeRepository cvsRepository;
    private final CourseRepository courseRepository;
    private final MainEducationMapper mainEducationMapper;
    private final CourseMapper courseMapper;

    public EducationAndCoursesResponseDto getEducationAndCoursesDto(Long id) {
        List<MainEducationResponseDto> educationById = getEducationById(id);
        List<CourseResponseDto> courseById = getCourseById(id);
        return new EducationAndCoursesResponseDto(educationById, courseById);
    }

    public List<MainEducationResponseDto> getEducationById(Long id) {
        return mainEducationRepository
                .findById(id)
                .map(mainEducationMapper::fromEntityToDto)
                .map(List::of)
                .orElse(Collections.emptyList());
    }

    public List<CourseResponseDto> getCourseById(Long id) {

        return courseRepository
                .findById(id)
                .map(courseMapper::fromEntityToDto)
                .map(List::of)
                .orElse(Collections.emptyList());
    }

    public void createEducationAndCourse(Long cvId, EducationAndCoursesRequestDto educationAndCoursesDto) {

        CurriculumVitae csv =
                cvsRepository.findById(cvId).orElseThrow(() -> new IllegalStateException("CVid not found"));

        List<MainEducation> mainEducationList = educationAndCoursesDto.mainEducation().stream()
                .map(dto -> {
                    MainEducation entity = mainEducationMapper.fromDtoToEntity(dto);
                    entity.setCv(csv);
                    return entity;
                })
                .toList();
        mainEducationRepository.saveAll(mainEducationList);

        List<Course> courseList = educationAndCoursesDto.courses().stream()
                .map(dto -> {
                    Course entity = courseMapper.fromDtoToEntity(dto);
                    entity.setCv(csv);
                    return entity;
                })
                .toList();
        courseRepository.saveAll(courseList);
    }
}
