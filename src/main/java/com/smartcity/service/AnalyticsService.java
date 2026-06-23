package com.smartcity.service;

import com.smartcity.model.AnalyticsStats;
import com.smartcity.model.Place;
import com.smartcity.repository.PlaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsService {

    private final PlaceRepository placeRepository;

    public AnalyticsService(PlaceRepository placeRepository) {
        this.placeRepository = placeRepository;
    }

    public AnalyticsStats computeStats() {
        // FR11: Total database load volume
        long totalPlaces = placeRepository.count();

        // FR12: Grid Integrity - count of fully operational entities
        long fullyOperational = placeRepository.countByStatus(Place.OperationalStatus.Fully_Operational);

        // FR13: High density hotspot via subquery
        List<String> hotspots = placeRepository.findHighDensityHotspot();
        String hotspotArea = hotspots.isEmpty() ? "N/A" : hotspots.get(0);
        long hotspotDensity = hotspots.isEmpty() ? 0 : placeRepository.countByLocationAreaName(hotspotArea);

        return new AnalyticsStats(totalPlaces, fullyOperational, hotspotArea, hotspotDensity);
    }
}
