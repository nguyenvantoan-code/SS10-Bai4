package com.re.hackathong.ss9service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "warehouse_keepers", indexes = {
    @Index(name = "idx_staff_code", columnList = "staff_code", unique = true)
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WarehouseKeeper {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "staff_code", unique = true, nullable = false)
    private String staffCode;
}

