package com.smartcity.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AnalyticsStats {
    private long totalPlaces;
    private long fullyOperationalCount;
    private String highDensityHotspot;
    private long hotspotDensity;
}
