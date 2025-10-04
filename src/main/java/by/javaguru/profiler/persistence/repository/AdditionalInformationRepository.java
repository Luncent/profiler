package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.AdditionalInformation;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AdditionalInformationRepository extends JpaRepository<AdditionalInformation, Long> {

    @Query(
            value =
                    "SELECT ai FROM AdditionalInformation ai LEFT JOIN FETCH ai.awards JOIN CurriculumVitae cv ON cv.id = ai.id WHERE cv.uuid = :uuid")
    Optional<AdditionalInformation> findByCvUuid(@Param("uuid") String uuid);

    @Modifying
    @Query(
            value =
                    "DELETE FROM AdditionalInformation ai WHERE ai.id = (SELECT cv.id FROM CurriculumVitae cv WHERE cv.uuid=:uuid)")
    void deleteByCvUuid(@Param("uuid") String uuid);
}
