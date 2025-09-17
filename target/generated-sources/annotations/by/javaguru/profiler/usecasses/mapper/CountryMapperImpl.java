package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Country;
import by.javaguru.profiler.usecasses.dto.CountryDto;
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
public class CountryMapperImpl implements CountryMapper {

    @Override
    public List<CountryDto> toDto(List<Country> countries) {
        if ( countries == null ) {
            return null;
        }

        List<CountryDto> list = new ArrayList<CountryDto>( countries.size() );
        for ( Country country : countries ) {
            list.add( toDto( country ) );
        }

        return list;
    }

    @Override
    public CountryDto toDto(Country country) {
        if ( country == null ) {
            return null;
        }

        Long id = null;
        String countryName = null;

        id = country.getId();
        countryName = country.getCountryName();

        CountryDto countryDto = new CountryDto( id, countryName );

        return countryDto;
    }
}
