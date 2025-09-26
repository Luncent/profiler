package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.AboutService;
import by.javaguru.profiler.usecasses.annotation.IsCvExists;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "About Controller", description = "API for working with about user")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cvs/{uuid}/about")
@Slf4j
@Validated
public class AboutApiController {

    private final AboutService aboutService;

    @Operation(summary = "Save about in the user's cv")
    @PostMapping
    public ResponseEntity<AboutResponseDto> saveAbout(
            @RequestBody @Valid AboutRequestDto request, @PathVariable(name = "uuid") @IsCvExists String uuid) {
        log.debug("Input data for creating CV about: {}", request);
        AboutResponseDto response = aboutService.save(request, uuid);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get about in the user's cv")
    @GetMapping
    public ResponseEntity<AboutResponseDto> getAbout(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        AboutResponseDto response = aboutService.getAboutByCvUuid(uuid);
        log.debug("Getting about of CV {} from database: {} ", uuid, response);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Update about in the user's cv")
    @PutMapping
    public ResponseEntity<AboutResponseDto> updateAbout(
            @RequestBody @Valid AboutRequestDto request, @PathVariable(name = "uuid") @IsCvExists String uuid) {
        AboutResponseDto response = aboutService.update(request, uuid);
        log.debug("Updated About from database: {} ", response);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Delete about from the user's cv")
    @DeleteMapping
    public ResponseEntity<Void> deleteAbout(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        log.debug("Deleting about for CV: {}", uuid);
        aboutService.deleteAboutByCvUuid(uuid);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
