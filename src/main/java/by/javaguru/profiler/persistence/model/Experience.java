package by.javaguru.profiler.persistence.model;

import by.javaguru.profiler.persistence.util.YearMonthDateAttributeConverter;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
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
@Table(name = "experience")
public class Experience {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "sequence_number", nullable = false)
    private Integer sequenceNumber;

    @Convert(converter = YearMonthDateAttributeConverter.class)
    @Column(name = "period_from", nullable = false, columnDefinition = "date")
    private YearMonth periodFrom;

    @Convert(converter = YearMonthDateAttributeConverter.class)
    @Column(name = "period_to", columnDefinition = "date")
    private YearMonth periodTo;

    @Column(name = "present_time", nullable = false)
    private Boolean presentTime;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "industry_id", nullable = false)
    private Industry industry;

    @Column(name = "company", nullable = false, length = 40)
    private String company;

    @Column(name = "position", nullable = false, length = 40)
    private String position;

    @ElementCollection
    @CollectionTable(name = "duties", joinColumns = @JoinColumn(name = "experience_id"))
    @Column(name = "duty_name", nullable = false, length = 120)
    private List<String> duties = new ArrayList<>();

    @Column(name = "achievements", length = 200)
    private String achievements;

    @Column(name = "link")
    private String link;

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
        Experience that = (Experience) o;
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
                + presentTime + ", " + "company = "
                + company + ", " + "position = "
                + position + ")";
    }
}
