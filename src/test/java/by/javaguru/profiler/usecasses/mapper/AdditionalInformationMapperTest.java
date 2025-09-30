package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.AdditionalInformation;
import by.javaguru.profiler.usecasses.dto.AdditionalInformationDto;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static by.javaguru.profiler.util.AdditionalInformationTestData.createValidAdditionalInformation;
import static by.javaguru.profiler.util.AdditionalInformationTestData.createValidAdditionalInformationDto;
import static org.assertj.core.api.Assertions.assertThat;

public class AdditionalInformationMapperTest {

    private static final AdditionalInformationMapper mapper = Mappers.getMapper(AdditionalInformationMapper.class);

    @Test
    void mapToEntity() {
        AdditionalInformation expectedAdditionalInformation = createValidAdditionalInformation();

        AdditionalInformationDto request = createValidAdditionalInformationDto();

        AdditionalInformation actual = mapper.mapToEntity(request);

        assertThat(expectedAdditionalInformation.getAdditionalInfo()).isEqualTo(actual.getAdditionalInfo());
        assertThat(expectedAdditionalInformation.getHobby()).isEqualTo(actual.getHobby());
        assertThat(expectedAdditionalInformation.getAwards()).isEqualTo(actual.getAwards());
    }

    @Test
    void mapToResponse() {
        AdditionalInformationDto expectedAdditionalInfo = createValidAdditionalInformationDto();

        AdditionalInformation additionalInformation = createValidAdditionalInformation();

        AdditionalInformation actual = mapper.mapToEntity(expectedAdditionalInfo);

        assertThat(additionalInformation.getAdditionalInfo()).isEqualTo(actual.getAdditionalInfo());
        assertThat(additionalInformation.getHobby()).isEqualTo(actual.getHobby());
        assertThat(additionalInformation.getAwards()).isEqualTo(actual.getAwards());
    }

    @Test
    void updateFromRequest() {
        AdditionalInformation additionalInformation = createValidAdditionalInformation();

        AdditionalInformationDto additionalInfoDto =
                new AdditionalInformationDto("NEW additional info", null, null);

        mapper.updateFromRequest(additionalInformation, additionalInfoDto);

        assertThat(additionalInformation.getAdditionalInfo()).isEqualTo("NEW additional info");
        assertThat(additionalInformation.getHobby()).isNotNull();
        assertThat(additionalInformation.getAwards().size()).isEqualTo(2);
    }
}
