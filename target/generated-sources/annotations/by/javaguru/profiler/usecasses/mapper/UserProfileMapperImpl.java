package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Country;
import by.javaguru.profiler.persistence.model.Image;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.persistence.model.Position;
import by.javaguru.profiler.persistence.model.UserProfile;
import by.javaguru.profiler.usecasses.dto.UserProfileDto;
import by.javaguru.profiler.usecasses.dto.UserProfileResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class UserProfileMapperImpl implements UserProfileMapper {

    @Override
    public UserProfile userProfileDtoToUserProfile(UserProfileDto userProfileDto) {
        if ( userProfileDto == null ) {
            return null;
        }

        UserProfile userProfile = new UserProfile();

        userProfile.setPhoneCode( userProfileDtoToPhoneCode( userProfileDto ) );
        userProfile.setProfileImage( userProfileDtoToImage( userProfileDto ) );
        userProfile.setName( userProfileDto.name() );
        userProfile.setSurname( userProfileDto.surname() );
        userProfile.setEmail( userProfileDto.email() );
        userProfile.setCellPhone( userProfileDto.cellPhone() );

        userProfile.setPosition( idToPosition(userProfileDto.positionId()) );
        userProfile.setCountry( idToCountry(userProfileDto.countryId()) );

        return userProfile;
    }

    @Override
    public UserProfileResponseDto userProfileToUserProfileResponseDto(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }

        String profileImageUuid = null;
        Long countryId = null;
        String country = null;
        Long phoneCodeId = null;
        Integer phoneCode = null;
        Long positionId = null;
        String position = null;
        String name = null;
        String surname = null;
        String email = null;
        String cellPhone = null;
        String uniqueStudentIdentifier = null;

        profileImageUuid = userProfileProfileImageUuid( userProfile );
        countryId = userProfileCountryId( userProfile );
        country = userProfileCountryCountryName( userProfile );
        phoneCodeId = userProfilePhoneCodeId( userProfile );
        phoneCode = userProfilePhoneCodeCode( userProfile );
        positionId = userProfilePositionId( userProfile );
        position = userProfilePositionName( userProfile );
        name = userProfile.getName();
        surname = userProfile.getSurname();
        email = userProfile.getEmail();
        cellPhone = userProfile.getCellPhone();
        uniqueStudentIdentifier = userProfile.getUniqueStudentIdentifier();

        UserProfileResponseDto userProfileResponseDto = new UserProfileResponseDto( name, surname, countryId, country, email, phoneCodeId, phoneCode, cellPhone, positionId, position, profileImageUuid, uniqueStudentIdentifier );

        return userProfileResponseDto;
    }

    protected PhoneCode userProfileDtoToPhoneCode(UserProfileDto userProfileDto) {
        if ( userProfileDto == null ) {
            return null;
        }

        PhoneCode phoneCode = new PhoneCode();

        phoneCode.setId( userProfileDto.phoneCodeId() );

        return phoneCode;
    }

    protected Image userProfileDtoToImage(UserProfileDto userProfileDto) {
        if ( userProfileDto == null ) {
            return null;
        }

        Image image = new Image();

        image.setUuid( userProfileDto.profileImageUuid() );

        return image;
    }

    private String userProfileProfileImageUuid(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }
        Image profileImage = userProfile.getProfileImage();
        if ( profileImage == null ) {
            return null;
        }
        String uuid = profileImage.getUuid();
        if ( uuid == null ) {
            return null;
        }
        return uuid;
    }

    private Long userProfileCountryId(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }
        Country country = userProfile.getCountry();
        if ( country == null ) {
            return null;
        }
        Long id = country.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String userProfileCountryCountryName(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }
        Country country = userProfile.getCountry();
        if ( country == null ) {
            return null;
        }
        String countryName = country.getCountryName();
        if ( countryName == null ) {
            return null;
        }
        return countryName;
    }

    private Long userProfilePhoneCodeId(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }
        PhoneCode phoneCode = userProfile.getPhoneCode();
        if ( phoneCode == null ) {
            return null;
        }
        Long id = phoneCode.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Integer userProfilePhoneCodeCode(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }
        PhoneCode phoneCode = userProfile.getPhoneCode();
        if ( phoneCode == null ) {
            return null;
        }
        Integer code = phoneCode.getCode();
        if ( code == null ) {
            return null;
        }
        return code;
    }

    private Long userProfilePositionId(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }
        Position position = userProfile.getPosition();
        if ( position == null ) {
            return null;
        }
        Long id = position.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String userProfilePositionName(UserProfile userProfile) {
        if ( userProfile == null ) {
            return null;
        }
        Position position = userProfile.getPosition();
        if ( position == null ) {
            return null;
        }
        String name = position.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
