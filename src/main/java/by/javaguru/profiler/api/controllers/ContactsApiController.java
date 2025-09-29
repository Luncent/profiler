package by.javaguru.profiler.api.controllers;

import by.javaguru.profiler.usecasses.annotation.IsCvExists;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import by.javaguru.profiler.usecasses.impl.ContactsServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Contact Controller", description = "API for working with contacts")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cvs/{uuid}/contact")
@Slf4j
@Validated
public class ContactsApiController {

    private final ContactsServiceImpl contactsService;

    @PostMapping
    @Operation(summary = "Save contact")
    public ResponseEntity<ContactsResponseDto> saveContacts(
            @RequestBody @Valid ContactsRequestDto requestDto, @PathVariable(name = "uuid") @IsCvExists String uuid) {
        return new ResponseEntity<>(contactsService.saveContacts(requestDto, uuid), HttpStatus.CREATED);
    }

    @PutMapping
    @Operation(summary = "Update contacts")
    public ResponseEntity<ContactsResponseDto> updateContacts(
            @RequestBody @Valid ContactsRequestDto requestDto, @PathVariable(name = "uuid") @IsCvExists String uuid) {
        return new ResponseEntity<>(contactsService.updateContacts(requestDto, uuid), HttpStatus.OK);
    }

    @GetMapping
    @Operation(summary = "Get contacts")
    public ResponseEntity<ContactsResponseDto> getContacts(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        return new ResponseEntity<>(contactsService.getContacts(uuid), HttpStatus.OK);
    }

    @DeleteMapping
    @Operation(summary = "Delete contacts")
    public ResponseEntity<Void> deleteContacts(@PathVariable(name = "uuid") @IsCvExists String uuid) {
        contactsService.deleteContacts(uuid);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
