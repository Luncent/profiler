package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.UserProfile;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    @Query("SELECT p from UserProfile p,User u where p.id = u.id and u.email = :username")
    Optional<UserProfile> findByUsername(@Param("username") String username);
}
