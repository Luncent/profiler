package by.javaguru.profiler.persistence.model;

import by.javaguru.profiler.persistence.util.YearDateAttributeConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Year;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.proxy.HibernateProxy;

@Builder(setterPrefix = "with")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "main_educations")
public class MainEducation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "sequence_number", nullable = false)
    private Integer sequenceNumber;

    @Convert(converter = YearDateAttributeConverter.class)
    @Column(name = "period_from", nullable = false, columnDefinition = "date")
    private Year periodFrom;

    @Convert(converter = YearDateAttributeConverter.class)
    @Column(name = "period_to", columnDefinition = "date")
    private Year periodTo;

    @Column(name = "present_time", nullable = false)
    private Boolean presentTime;

    @Column(name = "institution", nullable = false, length = 100)
    private String institution;

    @Column(name = "faculty", length = 40)
    private String faculty;

    @Column(name = "specialty", nullable = false, length = 100)
    private String specialty;

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy
                ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass()
                : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy
                ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass()
                : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        MainEducation that = (MainEducation) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy
                ? ((HibernateProxy) this)
                        .getHibernateLazyInitializer()
                        .getPersistentClass()
                        .hashCode()
                : getClass().hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + "id = "
                + id + ", " + "sequenceNumber = "
                + sequenceNumber + ", " + "periodFrom = "
                + periodFrom + ", " + "periodTo = "
                + periodTo + ", " + "presentTime = "
                + presentTime + ", " + "institution = "
                + institution + ", " + "faculty = "
                + faculty + ", " + "specialty = "
                + specialty + ")";
    }
}
