package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Institution;
import by.javaguru.profiler.usecasses.dto.InstitutionRequestDto;
import by.javaguru.profiler.usecasses.dto.InstitutionResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class InstitutionMapperImpl implements InstitutionMapper {

    @Override
    public InstitutionResponseDto fromEntityToDto(Institution institution) {
        if ( institution == null ) {
            return null;
        }

        Long id = null;
        String name = null;

        id = institution.getId();
        name = institution.getName();

        InstitutionResponseDto institutionResponseDto = new InstitutionResponseDto( id, name );

        return institutionResponseDto;
    }

    @Override
    public Institution fromDtoToEntity(InstitutionRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Institution institution = new Institution();

        institution.setName( dto.name() );

        return institution;
    }
}
