package com.smartcity.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "locations")
@Data
@NoArgsConstructor
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long locationId;

    @Column(unique = true, nullable = false, length = 100)
    private String areaName;

    @Column(length = 100)
    private String neighborhood;

    public Location(String areaName, String neighborhood) {
        this.areaName = areaName;
        this.neighborhood = neighborhood;
    }
}
