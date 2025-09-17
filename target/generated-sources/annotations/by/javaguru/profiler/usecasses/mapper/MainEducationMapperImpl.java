package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.MainEducation;
import by.javaguru.profiler.usecasses.dto.MainEducationRequestDto;
import by.javaguru.profiler.usecasses.dto.MainEducationResponseDto;
import java.time.Year;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:32+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class MainEducationMapperImpl implements MainEducationMapper {

    @Override
    public MainEducation fromDtoToEntity(MainEducationRequestDto requestDto) {
        if ( requestDto == null ) {
            return null;
        }

        MainEducation mainEducation = new MainEducation();

        mainEducation.setSequenceNumber( requestDto.sequenceNumber() );
        mainEducation.setPeriodFrom( requestDto.periodFrom() );
        mainEducation.setPeriodTo( requestDto.periodTo() );
        mainEducation.setPresentTime( requestDto.presentTime() );
        mainEducation.setInstitution( requestDto.institution() );
        mainEducation.setFaculty( requestDto.faculty() );
        mainEducation.setSpecialty( requestDto.specialty() );

        return mainEducation;
    }

    @Override
    public MainEducationResponseDto fromEntityToDto(MainEducation entity) {
        if ( entity == null ) {
            return null;
        }

        Integer sequenceNumber = null;
        Year periodFrom = null;
        Year periodTo = null;
        Boolean presentTime = null;
        String institution = null;
        String faculty = null;
        String specialty = null;

        sequenceNumber = entity.getSequenceNumber();
        periodFrom = entity.getPeriodFrom();
        periodTo = entity.getPeriodTo();
        presentTime = entity.getPresentTime();
        institution = entity.getInstitution();
        faculty = entity.getFaculty();
        specialty = entity.getSpecialty();

        MainEducationResponseDto mainEducationResponseDto = new MainEducationResponseDto( sequenceNumber, periodFrom, periodTo, presentTime, institution, faculty, specialty );

        return mainEducationResponseDto;
    }
}
