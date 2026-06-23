package com.smartcity.config;

import com.smartcity.model.*;
import com.smartcity.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(
            CategoryRepository categoryRepo,
            LocationRepository locationRepo,
            PlaceRepository placeRepo,
            UserRepository userRepo,
            PasswordEncoder passwordEncoder) {

        return args -> {
            // Users
            if (!userRepo.existsByUsername("admin")) {
                userRepo.save(new User("admin", "admin@smartcity.co.ke",
                        passwordEncoder.encode("Admin@1234"), User.Role.admin));
            }
            if (!userRepo.existsByUsername("operator")) {
                userRepo.save(new User("operator", "operator@smartcity.co.ke",
                        passwordEncoder.encode("Op@12345"), User.Role.operator));
            }

            // Locations
            if (locationRepo.count() == 0) {
                locationRepo.save(new Location("CBD", "Central Business District"));
                locationRepo.save(new Location("Westlands", "Westlands"));
                locationRepo.save(new Location("Kilimani", "Kilimani"));
                locationRepo.save(new Location("Lang'ata", "Lang'ata"));
                locationRepo.save(new Location("Upper Hill", "Upper Hill"));
            }

            // Categories
            if (categoryRepo.count() == 0) {
                categoryRepo.save(new Category("Commercial Buildings", Category.SectorType.Commercial));
                categoryRepo.save(new Category("Shopping Malls", Category.SectorType.Mall));
                categoryRepo.save(new Category("Hotels & Resorts", Category.SectorType.Hospitality));
                categoryRepo.save(new Category("Restaurants & Cafes", Category.SectorType.Food));
                categoryRepo.save(new Category("Tourist Attractions", Category.SectorType.Tourism));
                categoryRepo.save(new Category("Banks & Finance", Category.SectorType.Commercial));
            }

            // Places
            if (placeRepo.count() == 0) {
                Location cbd      = locationRepo.findByAreaName("CBD").orElseThrow();
                Location west     = locationRepo.findByAreaName("Westlands").orElseThrow();
                Location kilimani = locationRepo.findByAreaName("Kilimani").orElseThrow();
                Location langata  = locationRepo.findByAreaName("Lang'ata").orElseThrow();
                Location upper    = locationRepo.findByAreaName("Upper Hill").orElseThrow();

                Category malls      = categoryRepo.findByCategoryName("Shopping Malls").orElseThrow();
                Category hotels     = categoryRepo.findByCategoryName("Hotels & Resorts").orElseThrow();
                Category tourism    = categoryRepo.findByCategoryName("Tourist Attractions").orElseThrow();
                Category commercial = categoryRepo.findByCategoryName("Commercial Buildings").orElseThrow();
                Category food       = categoryRepo.findByCategoryName("Restaurants & Cafes").orElseThrow();

                place(placeRepo, "Westgate Shopping Mall",
                        "Premier upscale mall with international brands, restaurants and entertainment.",
                        malls, west, "Westlands Rd, Nairobi", "-1.2634", "36.8062",
                        Place.OperationalStatus.Fully_Operational);

                place(placeRepo, "Kenyatta International Convention Centre",
                        "Iconic landmark and conference facility in the heart of Nairobi CBD.",
                        commercial, cbd, "City Hall Way, Nairobi CBD", "-1.2884", "36.8233",
                        Place.OperationalStatus.Fully_Operational);

                place(placeRepo, "Nairobi National Park",
                        "Africa's only national park within a capital city. Wildlife safari experience.",
                        tourism, langata, "Langata Road, Nairobi", "-1.3667", "36.8500",
                        Place.OperationalStatus.Fully_Operational);

                place(placeRepo, "Sarit Centre",
                        "Long-established mall in Westlands with supermarket, cinema and retail outlets.",
                        malls, west, "Karuna Rd, Westlands", "-1.2611", "36.8069",
                        Place.OperationalStatus.Fully_Operational);

                place(placeRepo, "InterContinental Nairobi",
                        "Luxury 5-star hotel in the CBD offering world-class accommodation and dining.",
                        hotels, cbd, "City Hall Way, Nairobi", "-1.2890", "36.8240",
                        Place.OperationalStatus.Fully_Operational);

                place(placeRepo, "Java House Kilimani",
                        "Popular coffee chain with great ambiance, meals and specialty coffee.",
                        food, kilimani, "Ngong Rd, Kilimani", "-1.2940", "36.7840",
                        Place.OperationalStatus.Fully_Operational);

                place(placeRepo, "Upper Hill Medical Centre",
                        "Leading specialist medical facility in Nairobi's medical hub.",
                        commercial, upper, "Upper Hill Rd, Nairobi", "-1.2999", "36.8100",
                        Place.OperationalStatus.Under_Maintenance);

                place(placeRepo, "Uhuru Park",
                        "Public park and recreational space in central Nairobi, popular for events and leisure.",
                        tourism, cbd, "Uhuru Highway, Nairobi CBD", "-1.2880", "36.8160",
                        Place.OperationalStatus.Fully_Operational);

                place(placeRepo, "The Village Market",
                        "Shopping and entertainment complex featuring over 150 shops, restaurants and a fun park.",
                        malls, west, "Limuru Rd, Gigiri", "-1.2291", "36.8063",
                        Place.OperationalStatus.Fully_Operational);

                place(placeRepo, "Carnivore Restaurant",
                        "Nairobi's legendary nyama choma restaurant, famous for its open-pit barbecue dining.",
                        food, langata, "Langata Rd, Nairobi", "-1.3344", "36.7956",
                        Place.OperationalStatus.Fully_Operational);
            }
        };
    }

    private void place(PlaceRepository repo, String name, String desc,
                       Category cat, Location loc, String address,
                       String lat, String lng, Place.OperationalStatus status) {
        Place p = new Place();
        p.setName(name);
        p.setDescription(desc);
        p.setCategory(cat);
        p.setLocation(loc);
        p.setAddress(address);
        p.setLatitude(new BigDecimal(lat));
        p.setLongitude(new BigDecimal(lng));
        p.setStatus(status);
        repo.save(p);
    }
}
