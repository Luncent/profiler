package by.javaguru.profiler.usecasses.mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

import by.javaguru.profiler.persistence.model.AdditionalInformation;
import by.javaguru.profiler.usecasses.dto.AdditionalInformationDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = SPRING,
        builder = @Builder(disableBuilder = true))
public interface AdditionalInformationMapper {

    @Mapping(target = "id", ignore = true)
    AdditionalInformation mapToEntity(AdditionalInformationDto request);

    AdditionalInformationDto mapToResponse(AdditionalInformation additionalInformation);

    @Mapping(target = "id", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromRequest(
            @MappingTarget AdditionalInformation additionalInformation, AdditionalInformationDto request);
}
