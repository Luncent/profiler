package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Language;
import by.javaguru.profiler.usecasses.dto.LanguageResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class LanguageMapperImpl implements LanguageMapper {

    @Override
    public LanguageResponseDto fromEntityToDto(Language language) {
        if ( language == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        Boolean isTop = null;

        id = language.getId();
        name = language.getName();
        isTop = language.getIsTop();

        LanguageResponseDto languageResponseDto = new LanguageResponseDto( id, name, isTop );

        return languageResponseDto;
    }
}
