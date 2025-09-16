package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.Industry;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IndustryRepository extends JpaRepository<Industry, Long> {

    List<Industry> findAllByOrderById();

    Industry getIndustryById(Long industryId);
}
