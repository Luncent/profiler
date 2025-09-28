package by.javaguru.profiler.usecasses.dto;

import java.util.List;
import lombok.Builder;

@Builder(setterPrefix = "with")
public record EducationAndCoursesRequestDto(
        List<MainEducationRequestDto> mainEducation, List<CourseRequestDto> courses) {}
