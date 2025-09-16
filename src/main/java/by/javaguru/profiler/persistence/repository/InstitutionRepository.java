package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.Institution;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstitutionRepository extends JpaRepository<Institution, Long> {
    List<Institution> findAllByOrderByName();
}
