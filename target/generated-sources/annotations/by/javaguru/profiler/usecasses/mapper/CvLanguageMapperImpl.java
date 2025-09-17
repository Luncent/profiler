package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.CvLanguage;
import by.javaguru.profiler.persistence.model.Language;
import by.javaguru.profiler.persistence.model.LanguageProficiencyEnum;
import by.javaguru.profiler.usecasses.dto.CvLanguageRequestDto;
import by.javaguru.profiler.usecasses.dto.CvLanguageResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class CvLanguageMapperImpl extends CvLanguageMapper {

    @Override
    public CvLanguage fromDtoToEntity(CvLanguageRequestDto cvLanguageRequestDto) {
        if ( cvLanguageRequestDto == null ) {
            return null;
        }

        CvLanguage cvLanguage = new CvLanguage();

        cvLanguage.setProficiency( cvLanguageRequestDto.languageProficiency() );
        cvLanguage.setCertificateUrl( cvLanguageRequestDto.certificateUrl() );

        cvLanguage.setLanguage( languageService.getLanguageById(cvLanguageRequestDto.id()) );

        return cvLanguage;
    }

    @Override
    public CvLanguageResponseDto fromEntityToDto(CvLanguage cvLanguage) {
        if ( cvLanguage == null ) {
            return null;
        }

        String name = null;
        LanguageProficiencyEnum languageProficiency = null;
        Long id = null;
        String certificateUrl = null;

        name = cvLanguageLanguageName( cvLanguage );
        languageProficiency = cvLanguage.getProficiency();
        id = cvLanguageLanguageId( cvLanguage );
        certificateUrl = cvLanguage.getCertificateUrl();

        CvLanguageResponseDto cvLanguageResponseDto = new CvLanguageResponseDto( id, name, languageProficiency, certificateUrl );

        return cvLanguageResponseDto;
    }

    private String cvLanguageLanguageName(CvLanguage cvLanguage) {
        if ( cvLanguage == null ) {
            return null;
        }
        Language language = cvLanguage.getLanguage();
        if ( language == null ) {
            return null;
        }
        String name = language.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long cvLanguageLanguageId(CvLanguage cvLanguage) {
        if ( cvLanguage == null ) {
            return null;
        }
        Language language = cvLanguage.getLanguage();
        if ( language == null ) {
            return null;
        }
        Long id = language.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
