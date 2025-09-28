package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.Course;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findCourseById(Long cvId);
}
