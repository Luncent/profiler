package by.javaguru.profiler.usecasses.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import by.javaguru.profiler.persistence.model.About;
import by.javaguru.profiler.usecasses.dto.AboutRequestDto;
import by.javaguru.profiler.usecasses.dto.AboutResponseDto;
import by.javaguru.profiler.util.AboutTestData;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

class AboutMapperTest {

    private final AboutMapper aboutMapper = Mappers.getMapper(AboutMapper.class);

    @Test
    void fromEntityToDto_shouldMapAllFields() {
        About about = AboutTestData.createAbout().build();

        AboutResponseDto dto = aboutMapper.fromEntityToDto(about);

        assertNotNull(dto);
        assertEquals(about.getDescription(), dto.description());
        assertEquals(about.getSelfPresentation(), dto.selfPresentation());
    }

    @Test
    void fromDtoToEntity_shouldMapAllFields() {
        AboutRequestDto requestDto = AboutTestData.createAboutRequestDto().build();

        About entity = aboutMapper.fromDtoToEntity(requestDto);

        assertNotNull(entity);
        assertEquals(requestDto.description(), entity.getDescription());
        assertEquals(requestDto.selfPresentation(), entity.getSelfPresentation());
    }
}
