package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Industry;
import by.javaguru.profiler.usecasses.dto.IndustryResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class IndustryMapperImpl implements IndustryMapper {

    @Override
    public IndustryResponseDto fromEntityToDto(Industry industry) {
        if ( industry == null ) {
            return null;
        }

        Long id = null;
        String name = null;

        id = industry.getId();
        name = industry.getName();

        IndustryResponseDto industryResponseDto = new IndustryResponseDto( id, name );

        return industryResponseDto;
    }
}
