package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Skill;
import by.javaguru.profiler.usecasses.dto.SkillResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class SkillMapperImpl implements SkillMapper {

    @Override
    public SkillResponseDto fromEntityToDto(Skill skill) {
        if ( skill == null ) {
            return null;
        }

        Long id = null;
        String name = null;

        id = skill.getId();
        name = skill.getName();

        SkillResponseDto skillResponseDto = new SkillResponseDto( id, name );

        return skillResponseDto;
    }
}
