package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Course;
import by.javaguru.profiler.usecasses.dto.CourseRequestDto;
import by.javaguru.profiler.usecasses.dto.CourseResponseDto;
import java.time.YearMonth;
import java.util.List;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, builder = @Builder(disableBuilder = true))
public interface CourseMapper {

    @Mapping(target = "id", ignore = true)
    Course fromDtoToEntity(CourseRequestDto requestDto);

    CourseResponseDto fromEntityToDto(Course entity);

    List<CourseResponseDto> fromEntityToListDto(List<Course> entity);

    default YearMonth mapToYearMonth(Object value) {
        if (value instanceof YearMonth) {
            return (YearMonth) value;
        }
        return null;
    }

    default Object mapFromYearMonth(YearMonth yearMonth) {
        return yearMonth;
    }
}
