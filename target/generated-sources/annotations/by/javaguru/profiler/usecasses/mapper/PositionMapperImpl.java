package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Position;
import by.javaguru.profiler.usecasses.dto.PositionDto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:32+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class PositionMapperImpl implements PositionMapper {

    @Override
    public List<PositionDto> toListDto(List<Position> positions) {
        if ( positions == null ) {
            return null;
        }

        List<PositionDto> list = new ArrayList<PositionDto>( positions.size() );
        for ( Position position : positions ) {
            list.add( positionToPositionDto( position ) );
        }

        return list;
    }

    protected PositionDto positionToPositionDto(Position position) {
        if ( position == null ) {
            return null;
        }

        Long id = null;
        String name = null;

        id = position.getId();
        name = position.getName();

        PositionDto positionDto = new PositionDto( id, name );

        return positionDto;
    }
}
