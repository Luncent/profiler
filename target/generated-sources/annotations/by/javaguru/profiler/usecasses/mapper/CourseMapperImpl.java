package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Course;
import by.javaguru.profiler.usecasses.dto.CourseRequestDto;
import by.javaguru.profiler.usecasses.dto.CourseResponseDto;
import java.time.YearMonth;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:33+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class CourseMapperImpl implements CourseMapper {

    @Override
    public Course fromDtoToEntity(CourseRequestDto requestDto) {
        if ( requestDto == null ) {
            return null;
        }

        Course course = new Course();

        course.setSequenceNumber( requestDto.sequenceNumber() );
        course.setPeriodFrom( requestDto.periodFrom() );
        course.setPeriodTo( requestDto.periodTo() );
        course.setPresentTime( requestDto.presentTime() );
        course.setSchool( requestDto.school() );
        course.setCourseName( requestDto.courseName() );
        course.setDescription( requestDto.description() );
        course.setCertificateUrl( requestDto.certificateUrl() );

        return course;
    }

    @Override
    public CourseResponseDto fromEntityToDto(Course entity) {
        if ( entity == null ) {
            return null;
        }

        Integer sequenceNumber = null;
        YearMonth periodFrom = null;
        YearMonth periodTo = null;
        Boolean presentTime = null;
        String school = null;
        String courseName = null;
        String description = null;
        String certificateUrl = null;

        sequenceNumber = entity.getSequenceNumber();
        periodFrom = entity.getPeriodFrom();
        periodTo = entity.getPeriodTo();
        presentTime = entity.getPresentTime();
        school = entity.getSchool();
        courseName = entity.getCourseName();
        description = entity.getDescription();
        certificateUrl = entity.getCertificateUrl();

        CourseResponseDto courseResponseDto = new CourseResponseDto( sequenceNumber, periodFrom, periodTo, presentTime, school, courseName, description, certificateUrl );

        return courseResponseDto;
    }
}
