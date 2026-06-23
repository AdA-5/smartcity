package com.smartcity.service;

import com.smartcity.model.Category;
import com.smartcity.model.Location;
import com.smartcity.model.Place;
import com.smartcity.repository.CategoryRepository;
import com.smartcity.repository.LocationRepository;
import com.smartcity.repository.PlaceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PlaceService {

    private final PlaceRepository placeRepository;
    private final CategoryRepository categoryRepository;
    private final LocationRepository locationRepository;

    public PlaceService(PlaceRepository placeRepository,
                        CategoryRepository categoryRepository,
                        LocationRepository locationRepository) {
        this.placeRepository = placeRepository;
        this.categoryRepository = categoryRepository;
        this.locationRepository = locationRepository;
    }

    public List<Place> getAllPlaces() {
        return placeRepository.findAll();
    }

    public Optional<Place> getPlaceById(Long id) {
        return placeRepository.findById(id);
    }

    public List<Place> searchPlaces(String query) {
        if (query == null || query.isBlank()) {
            return placeRepository.findAll();
        }
        return placeRepository.searchPlaces(query.trim());
    }

    public List<Place> filterBySector(Category.SectorType sector) {
        return placeRepository.findBySector(sector);
    }

    public List<Place> filterByArea(String areaName) {
        return placeRepository.findByLocationAreaNameOrderByPlaceIdDesc(areaName);
    }

    @Transactional
    public Place savePlace(Place place) {
        return placeRepository.save(place);
    }

    @Transactional
    public void deletePlace(Long id) {
        placeRepository.deleteById(id);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    public Optional<Location> getLocationById(Long id) {
        return locationRepository.findById(id);
    }

    @Transactional
    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Transactional
    public Location saveLocation(Location location) {
        return locationRepository.save(location);
    }

    @Transactional
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    @Transactional
    public void deleteLocation(Long id) {
        locationRepository.deleteById(id);
    }
}
