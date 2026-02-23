package net.sepidan.insurtech.persistent.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Entity
@Table(name = "insurance_providers")
@NoArgsConstructor
@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class InsuranceProviders {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "insurance_provider_gen")
    @SequenceGenerator(name = "insurance_provider_gen", sequenceName = "insurance_provider_seq",
            allocationSize = 1)
    private Long id;

    @Column(name = "title",length = 100)
    @NonNull
    private String title;

    @Column(name = "logo",length = 100)
    private String logo;

    @Column(name = "rate", columnDefinition = "DECIMAL(23,8)")
    private BigDecimal rate;

    @CreationTimestamp
    @Column(name = "created_at")
    private ZonedDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private ZonedDateTime updatedAt;

    @Column(name = "deleted_at")
    private ZonedDateTime deletedAt;
}
