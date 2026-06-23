package com.smartcity.controller;

import com.smartcity.model.*;
import com.smartcity.service.AnalyticsService;
import com.smartcity.service.PlaceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final PlaceService placeService;
    private final AnalyticsService analyticsService;

    public AdminController(PlaceService placeService, AnalyticsService analyticsService) {
        this.placeService = placeService;
        this.analyticsService = analyticsService;
    }

    // ── Dashboard ──────────────────────────────────────────────────
    @GetMapping({"", "/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("stats", analyticsService.computeStats());
        model.addAttribute("places", placeService.getAllPlaces());
        return "admin/dashboard";
    }

    // ── New place form ─────────────────────────────────────────────
    @GetMapping("/places/new")
    public String newPlaceForm(Model model) {
        model.addAttribute("place", new Place());
        model.addAttribute("categories", placeService.getAllCategories());
        model.addAttribute("locations", placeService.getAllLocations());
        model.addAttribute("statuses", Place.OperationalStatus.values());
        model.addAttribute("formTitle", "Add New Entry");
        return "admin/place-form";
    }

    // ── Edit place form ────────────────────────────────────────────
    @GetMapping("/places/edit/{id}")
    public String editPlaceForm(@PathVariable Long id, Model model,
                                RedirectAttributes redirectAttrs) {
        Optional<Place> existing = placeService.getPlaceById(id);
        if (existing.isEmpty()) {
            redirectAttrs.addFlashAttribute("errorMsg", "Entry not found.");
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("place", existing.get());
        model.addAttribute("categories", placeService.getAllCategories());
        model.addAttribute("locations", placeService.getAllLocations());
        model.addAttribute("statuses", Place.OperationalStatus.values());
        model.addAttribute("formTitle", "Edit Entry: " + existing.get().getName());
        return "admin/place-form";
    }

    // ── Save (create or update) ────────────────────────────────────
    @PostMapping("/places/save")
    public String savePlace(
            @RequestParam(required = false) Long placeId,
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam Long categoryId,
            @RequestParam Long locationId,
            @RequestParam String address,
            @RequestParam(required = false) String contact,
            @RequestParam String latitude,
            @RequestParam String longitude,
            @RequestParam String status,
            RedirectAttributes redirectAttrs,
            Model model) {

        // Validate category and location
        Optional<Category> category = placeService.getCategoryById(categoryId);
        Optional<Location> location = placeService.getLocationById(locationId);

        if (category.isEmpty() || location.isEmpty()) {
            redirectAttrs.addFlashAttribute("errorMsg", "Invalid category or location.");
            return "redirect:/admin/dashboard";
        }

        // Load existing or create new
        Place place;
        if (placeId != null) {
            place = placeService.getPlaceById(placeId).orElse(new Place());
        } else {
            place = new Place();
        }

        place.setName(name.trim());
        place.setDescription(description.trim());
        place.setCategory(category.get());
        place.setLocation(location.get());
        place.setAddress(address.trim());
        place.setContact(contact != null ? contact.trim() : null);
        place.setLatitude(new BigDecimal(latitude));
        place.setLongitude(new BigDecimal(longitude));
        place.setStatus(Place.OperationalStatus.valueOf(status));

        placeService.savePlace(place);

        redirectAttrs.addFlashAttribute("successMsg",
                placeId != null ? "Entry updated successfully." : "Entry added successfully.");
        return "redirect:/admin/dashboard";
    }

    // ── Delete ─────────────────────────────────────────────────────
    @PostMapping("/places/delete/{id}")
    public String deletePlace(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        placeService.deletePlace(id);
        redirectAttrs.addFlashAttribute("successMsg", "Entry deleted.");
        return "redirect:/admin/dashboard";
    }

    // ── Categories ─────────────────────────────────────────────────
    @GetMapping("/categories")
    public String manageCategories(Model model) {
        model.addAttribute("categories", placeService.getAllCategories());
        model.addAttribute("sectorTypes", Category.SectorType.values());
        return "admin/categories";
    }

    @PostMapping("/categories/save")
    public String saveCategory(@RequestParam String categoryName,
                               @RequestParam Category.SectorType sectorType,
                               RedirectAttributes redirectAttrs) {
        placeService.saveCategory(new Category(categoryName, sectorType));
        redirectAttrs.addFlashAttribute("successMsg", "Category saved.");
        return "redirect:/admin/categories";
    }

    @PostMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        placeService.deleteCategory(id);
        redirectAttrs.addFlashAttribute("successMsg", "Category deleted.");
        return "redirect:/admin/categories";
    }

    // ── Locations ──────────────────────────────────────────────────
    @GetMapping("/locations")
    public String manageLocations(Model model) {
        model.addAttribute("locations", placeService.getAllLocations());
        return "admin/locations";
    }

    @PostMapping("/locations/save")
    public String saveLocation(@RequestParam String areaName,
                               @RequestParam(required = false) String neighborhood,
                               RedirectAttributes redirectAttrs) {
        placeService.saveLocation(new Location(areaName, neighborhood != null ? neighborhood : areaName));
        redirectAttrs.addFlashAttribute("successMsg", "Location saved.");
        return "redirect:/admin/locations";
    }

    @PostMapping("/locations/delete/{id}")
    public String deleteLocation(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        placeService.deleteLocation(id);
        redirectAttrs.addFlashAttribute("successMsg", "Location deleted.");
        return "redirect:/admin/locations";
    }
}
