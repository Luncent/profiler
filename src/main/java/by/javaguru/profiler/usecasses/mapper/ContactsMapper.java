package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface ContactsMapper {

    @Mapping(target = "phoneCode", source = "contact.phoneCode.code")
    @Mapping(target = "phoneCodeId", source = "contact.phoneCode.id")
    ContactsResponseDto toDto(Contacts contact);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "phoneCode", source = "phoneCode")
    Contacts toEntity(ContactsRequestDto requestDto, PhoneCode phoneCode, Long id);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "phoneCode", source = "phoneCode")
    void updateEntityFromDto(ContactsRequestDto requestDto, @MappingTarget Contacts contacts, PhoneCode phoneCode);
}
