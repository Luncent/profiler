package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.Contacts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ContactsRepository extends JpaRepository<Contacts, Long> {

    @Query("SELECT c FROM Contacts c JOIN FETCH c.phoneCode JOIN CurriculumVitae cv ON cv.id=c.id WHERE cv.uuid=:uuid")
    Contacts findByCVUuidAndFetchPhoneCode(@Param("uuid") String uuid);

    @Query("SELECT c FROM Contacts c JOIN CurriculumVitae cv ON cv.id=c.id WHERE cv.uuid=:uuid")
    Contacts findByCVUuid(@Param("uuid") String uuid);
}
