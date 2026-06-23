package com.smartcity.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;

    @Column(unique = true, nullable = false, length = 100)
    private String categoryName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SectorType sectorType;

    public enum SectorType {
        Commercial, Mall, Hospitality, Food, Tourism
    }

    public Category(String categoryName, SectorType sectorType) {
        this.categoryName = categoryName;
        this.sectorType = sectorType;
    }
}
