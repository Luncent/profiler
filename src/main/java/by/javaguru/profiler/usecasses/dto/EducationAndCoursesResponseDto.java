package by.javaguru.profiler.usecasses.dto;

import java.util.List;
import lombok.Builder;

@Builder(setterPrefix = "with")
public record EducationAndCoursesResponseDto(
        List<MainEducationResponseDto> mainEducation, List<CourseResponseDto> courses) {}
