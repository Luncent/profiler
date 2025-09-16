package by.javaguru.profiler.usecasses.mapper;

import static by.javaguru.profiler.util.PositionTestData.createPosition;
import static org.junit.jupiter.api.Assertions.assertEquals;

import by.javaguru.profiler.persistence.model.Position;
import by.javaguru.profiler.usecasses.dto.PositionDto;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

class PositionMapperTest {

    private final PositionMapper positionMapper = Mappers.getMapper(PositionMapper.class);

    @Test
    void shouldMapCorrectlyAllFieldWhenInvokeToListDto() {
        Position position = createPosition().build();
        List<PositionDto> mapperListDto = positionMapper.toListDto(List.of(position));
        assertEquals(position.getName(), mapperListDto.get(0).name());
        assertEquals(position.getId(), mapperListDto.get(0).id());
    }
}
