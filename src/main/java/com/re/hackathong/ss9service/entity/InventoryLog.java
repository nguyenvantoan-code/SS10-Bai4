package com.re.hackathong.ss9service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_logs", indexes = {
    @Index(name = "idx_timestamp", columnList = "timestamp"),
    @Index(name = "idx_action", columnList = "action")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "action", nullable = false)
    private String action;  // IMPORT, EXPORT

    @Column(name = "sku", nullable = false)
    private String sku;

    @Column(name = "quantity_changed", nullable = false)
    private Long quantityChanged;

    @Column(name = "keeper_id", nullable = false)
    private Long keeperId;

    @Column(name = "timestamp", updatable = false)
    @CreationTimestamp
    private LocalDateTime timestamp;
}

