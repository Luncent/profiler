package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.MainEducation;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MainEducationRepository extends JpaRepository<MainEducation, Long> {

    List<MainEducation> findByCvId(Long cvId);
}
