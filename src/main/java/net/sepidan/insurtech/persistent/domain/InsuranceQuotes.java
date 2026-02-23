package net.sepidan.insurtech.persistent.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import net.sepidan.insurtech.constant.CoverageType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "insurance_quotes")
@NoArgsConstructor
@Data
public class InsuranceQuotes {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "insurance_quotes_gen")
    @SequenceGenerator(name = "insurance_quotes_gen", sequenceName = "insurance_quotes_seq",
            allocationSize = 1)
    private Long id;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "provider_id")
    private InsuranceProviders provider;

    @Enumerated(EnumType.STRING)
    @NonNull
    private CoverageType coverage;

    @Column(name = "amount", columnDefinition = "DECIMAL(23,8)")
    private BigDecimal amount;

    @Column(name = "tax_amount", columnDefinition = "DECIMAL(23,8)")
    private BigDecimal tax_amount;

    @Column(name = "grand_total_amount", columnDefinition = "DECIMAL(23,8)")
    private BigDecimal grandTotal;

    @CreationTimestamp
    @Column(name = "created_at")
    private ZonedDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private ZonedDateTime updatedAt;

    @Column(name = "deleted_at")
    private ZonedDateTime deletedAt;
}
