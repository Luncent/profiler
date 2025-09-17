package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Country;
import by.javaguru.profiler.persistence.model.CurriculumVitae;
import by.javaguru.profiler.persistence.model.Image;
import by.javaguru.profiler.persistence.model.Position;
import by.javaguru.profiler.usecasses.dto.CurriculumVitaeResponseDto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class CurriculumVitaeMapperImpl implements CurriculumVitaeMapper {

    @Override
    public CurriculumVitaeResponseDto curriculumVitaeToCurriculumVitaeResponseDto(CurriculumVitae curriculumVitae) {
        if ( curriculumVitae == null ) {
            return null;
        }

        String imageUuid = null;
        Long positionId = null;
        String position = null;
        Long countryId = null;
        String country = null;
        String uuid = null;
        String name = null;
        String surname = null;
        String city = null;
        boolean isReadyToRelocate = false;
        boolean isReadyForRemoteWork = false;
        String status = null;

        imageUuid = curriculumVitaeImageUuid( curriculumVitae );
        positionId = curriculumVitaePositionId( curriculumVitae );
        position = curriculumVitaePositionName( curriculumVitae );
        countryId = curriculumVitaeCountryId( curriculumVitae );
        country = curriculumVitaeCountryCountryName( curriculumVitae );
        uuid = curriculumVitae.getUuid();
        name = curriculumVitae.getName();
        surname = curriculumVitae.getSurname();
        city = curriculumVitae.getCity();
        isReadyToRelocate = map( curriculumVitae.getIsReadyToRelocate() );
        isReadyForRemoteWork = map( curriculumVitae.getIsReadyForRemoteWork() );
        if ( curriculumVitae.getStatus() != null ) {
            status = curriculumVitae.getStatus().name();
        }

        Boolean isCompetencesExists = mapList(curriculumVitae.getLanguages(), curriculumVitae.getSkills());
        Boolean isEducationsExists = mapList(curriculumVitae.getMainEducations(), curriculumVitae.getCourses());
        Boolean isAboutExists = map(curriculumVitae.getAbout());
        Boolean isContactsExists = map(curriculumVitae.getContacts());
        Boolean isExperienceExists = mapList(curriculumVitae.getExperience());
        Boolean isAdditionalInformationExists = map(curriculumVitae.getAdditionalInformation());
        Boolean isRecommendationsExists = mapList(curriculumVitae.getRecommendations());

        CurriculumVitaeResponseDto curriculumVitaeResponseDto = new CurriculumVitaeResponseDto( uuid, imageUuid, name, surname, positionId, position, countryId, country, city, isReadyToRelocate, isReadyForRemoteWork, isContactsExists, isAboutExists, isCompetencesExists, isExperienceExists, isEducationsExists, isAdditionalInformationExists, isRecommendationsExists, status );

        return curriculumVitaeResponseDto;
    }

    @Override
    public List<CurriculumVitaeResponseDto> curriculumVitaeListToCurriculumVitaeResponseDtoList(List<CurriculumVitae> curriculumVitaeList) {
        if ( curriculumVitaeList == null ) {
            return null;
        }

        List<CurriculumVitaeResponseDto> list = new ArrayList<CurriculumVitaeResponseDto>( curriculumVitaeList.size() );
        for ( CurriculumVitae curriculumVitae : curriculumVitaeList ) {
            list.add( curriculumVitaeToCurriculumVitaeResponseDto( curriculumVitae ) );
        }

        return list;
    }

    private String curriculumVitaeImageUuid(CurriculumVitae curriculumVitae) {
        if ( curriculumVitae == null ) {
            return null;
        }
        Image image = curriculumVitae.getImage();
        if ( image == null ) {
            return null;
        }
        String uuid = image.getUuid();
        if ( uuid == null ) {
            return null;
        }
        return uuid;
    }

    private Long curriculumVitaePositionId(CurriculumVitae curriculumVitae) {
        if ( curriculumVitae == null ) {
            return null;
        }
        Position position = curriculumVitae.getPosition();
        if ( position == null ) {
            return null;
        }
        Long id = position.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String curriculumVitaePositionName(CurriculumVitae curriculumVitae) {
        if ( curriculumVitae == null ) {
            return null;
        }
        Position position = curriculumVitae.getPosition();
        if ( position == null ) {
            return null;
        }
        String name = position.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long curriculumVitaeCountryId(CurriculumVitae curriculumVitae) {
        if ( curriculumVitae == null ) {
            return null;
        }
        Country country = curriculumVitae.getCountry();
        if ( country == null ) {
            return null;
        }
        Long id = country.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String curriculumVitaeCountryCountryName(CurriculumVitae curriculumVitae) {
        if ( curriculumVitae == null ) {
            return null;
        }
        Country country = curriculumVitae.getCountry();
        if ( country == null ) {
            return null;
        }
        String countryName = country.getCountryName();
        if ( countryName == null ) {
            return null;
        }
        return countryName;
    }
}
