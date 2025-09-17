package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.usecasses.dto.CountryDto;
import by.javaguru.profiler.usecasses.dto.PhoneCodeDto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class PhoneCodeMapperImpl implements PhoneCodeMapper {

    @Autowired
    private CountryMapper countryMapper;

    @Override
    public List<PhoneCodeDto> toDto(List<PhoneCode> phoneCodes) {
        if ( phoneCodes == null ) {
            return null;
        }

        List<PhoneCodeDto> list = new ArrayList<PhoneCodeDto>( phoneCodes.size() );
        for ( PhoneCode phoneCode : phoneCodes ) {
            list.add( phoneCodeToPhoneCodeDto( phoneCode ) );
        }

        return list;
    }

    protected PhoneCodeDto phoneCodeToPhoneCodeDto(PhoneCode phoneCode) {
        if ( phoneCode == null ) {
            return null;
        }

        Long id = null;
        Integer code = null;
        CountryDto country = null;

        id = phoneCode.getId();
        code = phoneCode.getCode();
        country = countryMapper.toDto( phoneCode.getCountry() );

        PhoneCodeDto phoneCodeDto = new PhoneCodeDto( id, code, country );

        return phoneCodeDto;
    }
}
