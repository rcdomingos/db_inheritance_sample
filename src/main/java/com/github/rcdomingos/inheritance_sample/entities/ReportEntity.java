package com.github.rcdomingos.inheritance_sample.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.Hibernate;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.generator.EventType;

import java.time.Instant;
import java.util.Objects;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Entity
@Table(name = "tb_reports")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "nm_report_type", discriminatorType = DiscriminatorType.STRING)
public abstract class ReportEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_report")
    private Long id;

    @Generated(event = EventType.INSERT)
    @Column(name = "ds_external_id", nullable = false, unique = true, length = 36, updatable = false)
    private String externalId;

    @Column(name = "nm_name")
    private String name;

    @Column(name = "ds_description")
    private String description;

    @Column(name = "ds_username", nullable = false, length = 100)
    private String username;

    @CreationTimestamp
    @Column(name = "dt_created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "dt_updated_at", nullable = false)
    private Instant updatedAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        ReportEntity that = (ReportEntity) o;
        return externalId != null && Objects.equals(externalId, that.externalId);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}
