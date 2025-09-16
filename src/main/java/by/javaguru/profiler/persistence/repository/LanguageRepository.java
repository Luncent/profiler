package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.Language;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface LanguageRepository extends JpaRepository<Language, Long> {

    List<Language> findAllByOrderByName();

    @Query("SELECT (count(l)=?2) FROM Language l where l.id IN (?1)")
    Boolean existsAllByIds(List<Long> languageIds, Integer size);

    Language getLanguageById(Long languageId);
}
