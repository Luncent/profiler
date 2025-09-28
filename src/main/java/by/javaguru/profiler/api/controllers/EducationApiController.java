package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.dto.EducationAndCoursesRequestDto;
import by.javaguru.profiler.usecasses.dto.EducationAndCoursesResponseDto;
import by.javaguru.profiler.usecasses.impl.EducationServiceImp;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "EducationController!", description = "API for working with CV's")
@RestController
@RequestMapping("/api/v1/cvs/{id}/education")
@RequiredArgsConstructor
public class EducationApiController {

    private final EducationServiceImp educationService;

    @GetMapping()
    public ResponseEntity<EducationAndCoursesResponseDto> getMainEducation(
            @Parameter(description = "id of the CV") @PathVariable("id") Long id) {
        return ResponseEntity.ok(educationService.getEducationAndCoursesDto(id));
    }

    @PostMapping()
    public ResponseEntity<EducationAndCoursesRequestDto> createEducation(
            @PathVariable("id") Long id, @Valid @RequestBody EducationAndCoursesRequestDto educationAndCoursesDto) {
        educationService.createEducationAndCourse(id, educationAndCoursesDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
