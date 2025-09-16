package by.javaguru.profiler.persistence.model;

import by.javaguru.profiler.persistence.util.YearMonthDateAttributeConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import java.time.YearMonth;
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
@Embeddable
@Table(name = "awards")
public class Award {

    @Column(name = "title", length = 30, nullable = false)
    private String title;

    @Convert(converter = YearMonthDateAttributeConverter.class)
    @Column(name = "date")
    private YearMonth date;

    @Column(name = "issuer", length = 25)
    private String issuer;

    @Column(name = "description", length = 70)
    private String description;

    @Column(name = "link", length = 255)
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
        Award award = (Award) o;
        return getTitle() != null
                && Objects.equals(getTitle(), award.getTitle())
                && getDate() != null
                && Objects.equals(getDate(), award.getDate())
                && getIssuer() != null
                && Objects.equals(getIssuer(), award.getIssuer())
                && getDescription() != null
                && Objects.equals(getDescription(), award.getDescription())
                && getLink() != null
                && Objects.equals(getLink(), award.getLink());
    }

    @Override
    public final int hashCode() {
        return Objects.hash(title, date, issuer, description, link);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + "title = "
                + title + ", " + "date = "
                + date + ", " + "issuer = "
                + issuer + ", " + "description = "
                + description + ", " + "link = "
                + link + ")";
    }
}
