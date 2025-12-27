package com.project.ecommerce_product_service.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremented
    private Long id;
    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdBy;
    @LastModifiedDate
    private LocalDateTime updatedBy;
}
