package by.javaguru.profiler.usecasses;

import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;

public interface ContactsService {

    ContactsResponseDto saveContacts(ContactsRequestDto requestDto, String uuid);

    ContactsResponseDto updateContacts(ContactsRequestDto requestDto, String uuid);

    void deleteContacts(String uuid);

    ContactsResponseDto getContacts(String uuid);
}
