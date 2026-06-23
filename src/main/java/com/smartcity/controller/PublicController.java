package com.smartcity.controller;

import com.smartcity.model.AnalyticsStats;
import com.smartcity.model.Category;
import com.smartcity.model.Place;
import com.smartcity.service.AnalyticsService;
import com.smartcity.service.PlaceService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class PublicController {

    private final PlaceService placeService;
    private final AnalyticsService analyticsService;

    public PublicController(PlaceService placeService, AnalyticsService analyticsService) {
        this.placeService = placeService;
        this.analyticsService = analyticsService;
    }

    private void addAuthAttributes(Model model, Authentication auth) {
        boolean loggedIn = auth != null && auth.isAuthenticated()
                && !auth.getName().equals("anonymousUser");
        model.addAttribute("isLoggedIn", loggedIn);
        if (loggedIn) {
            model.addAttribute("username", auth.getName());
            boolean isAdmin = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")
                               || a.getAuthority().equals("ROLE_OPERATOR"));
            model.addAttribute("isAdmin", isAdmin);
        } else {
            model.addAttribute("username", "");
            model.addAttribute("isAdmin", false);
        }
    }

    @GetMapping("/")
    public String homepage(Model model, Authentication auth,
                           @RequestParam(required = false) String search,
                           @RequestParam(required = false) String sector,
                           @RequestParam(required = false) String area) {

        List<Place> places;
        if (search != null && !search.isBlank()) {
            places = placeService.searchPlaces(search);
            model.addAttribute("searchQuery", search);
        } else if (sector != null && !sector.isBlank()) {
            try {
                places = placeService.filterBySector(Category.SectorType.valueOf(sector));
                model.addAttribute("activeSector", sector);
            } catch (IllegalArgumentException e) {
                places = placeService.getAllPlaces();
            }
        } else if (area != null && !area.isBlank()) {
            places = placeService.filterByArea(area);
            model.addAttribute("activeArea", area);
        } else {
            places = placeService.getAllPlaces();
        }

        AnalyticsStats stats = analyticsService.computeStats();
        model.addAttribute("places", places);
        model.addAttribute("stats", stats);
        model.addAttribute("sectors", Category.SectorType.values());
        model.addAttribute("locations", placeService.getAllLocations());
        addAuthAttributes(model, auth);

        return "index";
    }

    @GetMapping("/search")
    @ResponseBody
    public List<Place> asyncSearch(@RequestParam String q) {
        return placeService.searchPlaces(q);
    }

    @GetMapping("/places/{id}")
    public String placeDetail(@PathVariable Long id, Model model, Authentication auth) {
        Optional<Place> place = placeService.getPlaceById(id);
        if (place.isEmpty()) return "redirect:/";
        model.addAttribute("place", place.get());
        addAuthAttributes(model, auth);
        return "place-detail";
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error, Model model) {
        if (error != null) model.addAttribute("loginError", "Wrong username or password.");
        return "login";
    }
}
