package by.javaguru.profiler.usecasses.impl;

import static by.javaguru.profiler.util.SkillTestData.createSkill;
import static by.javaguru.profiler.util.SkillTestData.createSkillResponseDto;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import by.javaguru.profiler.persistence.model.Skill;
import by.javaguru.profiler.persistence.repository.SkillRepository;
import by.javaguru.profiler.usecasses.dto.SkillResponseDto;
import by.javaguru.profiler.usecasses.mapper.SkillMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SkillServiceImplTest {

    @InjectMocks
    private SkillServiceImpl skillService;

    @Mock
    private SkillMapper skillMapper;

    @Mock
    private SkillRepository skillRepository;

    @Test
    void shouldReturnAllSkillsWithoutPositionIdWhenInvokeGetSkills() {
        Skill skill = createSkill();
        SkillResponseDto skillResponseDto = createSkillResponseDto().build();

        when(skillRepository.findAllByOrderByName()).thenReturn(List.of(skill));
        when(skillMapper.fromEntityToDto(skill)).thenReturn(skillResponseDto);

        List<SkillResponseDto> skills = skillService.getSkills(null);
        assertEquals(1, skills.size());
    }

    @Test
    void shouldReturnSkillsByPositionIdWhenInvokeGetSkills() {
        Skill skill = createSkill();
        SkillResponseDto skillResponseDto = createSkillResponseDto().build();
        Long positionId = 1L;

        when(skillRepository.findSkillsByPositionsIdOrderByName(positionId)).thenReturn(List.of(skill));
        when(skillMapper.fromEntityToDto(skill)).thenReturn(skillResponseDto);

        List<SkillResponseDto> skills = skillService.getSkills(positionId);
        assertEquals(1L, skills.size());
    }
}
