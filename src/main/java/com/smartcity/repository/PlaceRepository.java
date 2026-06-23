package com.smartcity.repository;

import com.smartcity.model.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {

    // Multi-column dynamic search (FR8, FR9)
    @Query("SELECT p FROM Place p " +
           "JOIN p.category c " +
           "JOIN p.location l " +
           "WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%')) " +
           "OR LOWER(p.description) LIKE LOWER(CONCAT('%', :search, '%')) " +
           "OR LOWER(c.categoryName) LIKE LOWER(CONCAT('%', :search, '%')) " +
           "OR LOWER(l.areaName) LIKE LOWER(CONCAT('%', :search, '%')) " +
           "ORDER BY p.placeId DESC")
    List<Place> searchPlaces(@Param("search") String search);

    // Filter by category sector
    @Query("SELECT p FROM Place p WHERE p.category.sectorType = :sector ORDER BY p.placeId DESC")
    List<Place> findBySector(@Param("sector") com.smartcity.model.Category.SectorType sector);

    // Grid Integrity count (FR12)
    long countByStatus(Place.OperationalStatus status);

    // High density hotspot (FR13)
    @Query("SELECT l.areaName FROM Place p JOIN p.location l " +
           "GROUP BY l.areaName ORDER BY COUNT(p.placeId) DESC")
    List<String> findHighDensityHotspot();

    // Hotspot density count
    @Query("SELECT COUNT(p) FROM Place p WHERE p.location.areaName = :areaName")
    long countByLocationAreaName(@Param("areaName") String areaName);

    // Filter by location area
    List<Place> findByLocationAreaNameOrderByPlaceIdDesc(String areaName);
}
