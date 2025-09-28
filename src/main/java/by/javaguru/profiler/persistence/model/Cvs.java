package by.javaguru.profiler.persistence.model;

import jakarta.persistence.*;
import java.util.UUID;
import lombok.*;

@Builder(setterPrefix = "with")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "cvs")
public class Cvs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "CHAR(36)")
    private UUID uuid;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, length = 50)
    private String surname;

    @Column(name = "country_id", nullable = false)
    private Long countryId;

    @Column(name = "position_id", nullable = false)
    private Long positionId;

    @Column(nullable = false, length = 50)
    private String city;

    @Column(name = "is_ready_to_relocate")
    private Boolean readyToRelocate;

    @Column(name = "is_ready_for_remote_work")
    private Boolean readyForRemoteWork;

    @Column(name = "image_id")
    private Long imageId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CvStatus status;
}
