package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.AdditionalInformationService;
import by.javaguru.profiler.usecasses.annotation.IsCvExists;
import by.javaguru.profiler.usecasses.dto.AdditionalInformationDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Additional Information controller", description = "API for working with cv's additional information")
@RestController
@RequestMapping("/api/v1/cvs/{uuid}/additional-information")
@RequiredArgsConstructor
@Validated
public class AdditionalInformationApiController {

    private final AdditionalInformationService additionalInformationService;

    @PostMapping
    @Operation(summary = "Save additional information")
    public ResponseEntity<AdditionalInformationDto> save(
            @RequestBody @Valid AdditionalInformationDto additionalInformationDto,
            @PathVariable(name = "uuid") @IsCvExists String uuid) {
        return new ResponseEntity<>(
                additionalInformationService.save(additionalInformationDto, uuid), HttpStatus.CREATED);
    }

    @PutMapping
    @Operation(summary = "Update additional information")
    public ResponseEntity<AdditionalInformationDto> update(
            @RequestBody @Valid AdditionalInformationDto additionalInformationDto,
            @PathVariable(name = "uuid") @IsCvExists String uuid) {
        return new ResponseEntity<>(additionalInformationService.update(additionalInformationDto, uuid), HttpStatus.OK);
    }

    @GetMapping
    @Operation(summary = "Get additional information")
    public ResponseEntity<AdditionalInformationDto> findByCvUuid(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        return ResponseEntity.ok(additionalInformationService.findByCvUuid(uuid));
    }

    @DeleteMapping
    @Operation(summary = "Delete additional information")
    public ResponseEntity<Void> delete(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        additionalInformationService.deleteByCvUuid(uuid);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
