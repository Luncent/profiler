package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.CvLanguage;
import by.javaguru.profiler.persistence.model.Skill;
import by.javaguru.profiler.usecasses.dto.CompetenceResponseDto;
import by.javaguru.profiler.usecasses.dto.CvLanguageResponseDto;
import by.javaguru.profiler.usecasses.dto.SkillResponseDto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:32+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class CompetenceMapperImpl implements CompetenceMapper {

    @Autowired
    private SkillMapper skillMapper;
    @Autowired
    private CvLanguageMapper cvLanguageMapper;

    @Override
    public CompetenceResponseDto fromEntitiesToDto(List<Skill> skills, List<CvLanguage> languages) {
        if ( skills == null && languages == null ) {
            return null;
        }

        List<SkillResponseDto> skills1 = null;
        skills1 = skillListToSkillResponseDtoList( skills );
        List<CvLanguageResponseDto> languages1 = null;
        languages1 = cvLanguageListToCvLanguageResponseDtoList( languages );

        CompetenceResponseDto competenceResponseDto = new CompetenceResponseDto( languages1, skills1 );

        return competenceResponseDto;
    }

    protected List<CvLanguageResponseDto> cvLanguageListToCvLanguageResponseDtoList(List<CvLanguage> list) {
        if ( list == null ) {
            return null;
        }

        List<CvLanguageResponseDto> list1 = new ArrayList<CvLanguageResponseDto>( list.size() );
        for ( CvLanguage cvLanguage : list ) {
            list1.add( cvLanguageMapper.fromEntityToDto( cvLanguage ) );
        }

        return list1;
    }

    protected List<SkillResponseDto> skillListToSkillResponseDtoList(List<Skill> list) {
        if ( list == null ) {
            return null;
        }

        List<SkillResponseDto> list1 = new ArrayList<SkillResponseDto>( list.size() );
        for ( Skill skill : list ) {
            list1.add( skillMapper.fromEntityToDto( skill ) );
        }

        return list1;
    }
}
