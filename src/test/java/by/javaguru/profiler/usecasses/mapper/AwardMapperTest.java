package by.javaguru.profiler.usecasses.mapper;

import static by.javaguru.profiler.util.AdditionalInformationTestData.createValidAward;
import static by.javaguru.profiler.util.AdditionalInformationTestData.createValidAwardDto;
import static org.assertj.core.api.Assertions.assertThat;

import by.javaguru.profiler.persistence.model.Award;
import by.javaguru.profiler.usecasses.dto.AwardDto;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

public class AwardMapperTest {

    private final AwardMapper awardMapper = Mappers.getMapper(AwardMapper.class);

    @Test
    void fromDtoToEntity() {
        Award expectedAward = createValidAward();
        AwardDto awardDto = createValidAwardDto();
        Award actualAward = awardMapper.fromDtoToEntity(awardDto);

        assertThat(expectedAward).isEqualTo(actualAward);
    }

    @Test
    void fromEntityToDto() {
        AwardDto expectedAwardDto = createValidAwardDto();
        Award award = createValidAward();
        AwardDto actualAwardDto = awardMapper.fromEntityToDto(award);
        assertThat(expectedAwardDto).isEqualTo(actualAwardDto);
    }
}
