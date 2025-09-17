package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Award;
import by.javaguru.profiler.usecasses.dto.AwardDto;
import java.time.YearMonth;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class AwardMapperImpl implements AwardMapper {

    @Override
    public Award fromDtoToEntity(AwardDto requestDto) {
        if ( requestDto == null ) {
            return null;
        }

        Award award = new Award();

        award.setTitle( requestDto.title() );
        award.setDate( requestDto.date() );
        award.setIssuer( requestDto.issuer() );
        award.setDescription( requestDto.description() );
        award.setLink( requestDto.link() );

        return award;
    }

    @Override
    public AwardDto fromEntityToDto(Award entity) {
        if ( entity == null ) {
            return null;
        }

        String title = null;
        YearMonth date = null;
        String issuer = null;
        String description = null;
        String link = null;

        title = entity.getTitle();
        date = entity.getDate();
        issuer = entity.getIssuer();
        description = entity.getDescription();
        link = entity.getLink();

        AwardDto awardDto = new AwardDto( title, date, issuer, description, link );

        return awardDto;
    }
}
