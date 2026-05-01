package hr.algebra.triplog.config;

import hr.algebra.triplog.entity.Trip;
import hr.algebra.triplog.entity.User;
import hr.algebra.triplog.enums.Role;
import hr.algebra.triplog.enums.TripStatus;
import hr.algebra.triplog.enums.TripType;
import hr.algebra.triplog.repository.TripRepository;
import hr.algebra.triplog.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final TripRepository tripRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
        UserRepository userRepository,
        TripRepository tripRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.tripRepository = tripRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (userRepository.count() > 0) return;

        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@triplog.hr");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(Role.ADMIN);
        admin = userRepository.save(admin);

        User user = new User();
        user.setUsername("user");
        user.setEmail("user@triplog.hr");
        user.setPassword(passwordEncoder.encode("user123"));
        user.setRole(Role.USER);
        userRepository.save(user);

        createTrip("Lisbon", "Portugal", "Europe",
            TripType.CITY_BREAK, TripStatus.COMPLETED,
            LocalDate.of(2024, 8, 15), LocalDate.of(2024, 8, 22), 7,
            new BigDecimal("850.00"),
            "Selina Lisbon Secret Garden",
            "Solo trip",
            9, "Tram 28 ride, Belem pastries, Time Out Market",
            "Pastel de nata at Manteigaria was unreal. Got lost in Alfama and ended up at the best fado bar by accident.", admin);

        createTrip("Tokyo", "Japan", "Asia",
            TripType.CITY_BREAK, TripStatus.COMPLETED,
            LocalDate.of(2024, 4, 3), LocalDate.of(2024, 4, 14), 11,
            new BigDecimal("2400.00"),
            "Hotel Gracery Shinjuku",
            "With partner",
            10, "Cherry blossoms in Ueno Park, Tsukiji breakfast, TeamLab Borderless",
            "Cherry blossom timing was perfect. Did the standard tourist circuit but the best moments were random izakaya stops in Shibuya backstreets.", admin);

        createTrip("Bali", "Indonesia", "Asia",
            TripType.BEACH, TripStatus.COMPLETED,
            LocalDate.of(2024, 1, 10), LocalDate.of(2024, 1, 24), 14,
            new BigDecimal("1600.00"),
            "Villas in Canggu and Ubud",
            "With friends",
            8, "Rice terraces in Tegallalang, surfing at Echo Beach, Ubud monkey forest",
            "Two weeks split between Canggu (surf, party) and Ubud (yoga, jungle). Bali belly hit on day 5 but recovered fast.", admin);

        createTrip("Reykjavik", "Iceland", "Europe",
            TripType.ROAD_TRIP, TripStatus.BOOKED,
            LocalDate.of(2025, 9, 18), LocalDate.of(2025, 9, 28), 10,
            new BigDecimal("3200.00"),
            "Camper van rental",
            "With partner",
            null, "Ring Road, Northern Lights, Blue Lagoon",
            "Booked a camper van for the full Ring Road. Crossing fingers for clear skies for the aurora.", admin);

        createTrip("Patagonia", "Argentina", "South America",
            TripType.HIKING, TripStatus.PLANNING,
            LocalDate.of(2026, 2, 1), LocalDate.of(2026, 2, 21), 21,
            new BigDecimal("4500.00"),
            "Mix of refugios and Airbnb",
            "With friends",
            null, "W Trek in Torres del Paine, Perito Moreno glacier",
            "Planning a 3-week trip combining Argentina and Chile. Need to book the W Trek refugios soon.", admin);

        createTrip("Marrakech", "Morocco", "Africa",
            TripType.CITY_BREAK, TripStatus.COMPLETED,
            LocalDate.of(2023, 11, 5), LocalDate.of(2023, 11, 11), 6,
            new BigDecimal("700.00"),
            "Riad Yasmine",
            "With friends",
            8, "Jardin Majorelle, Atlas mountains day trip, souks of medina",
            "Riad with rooftop pool was a dream. Haggling in the souks took some time to get used to.", admin);

        createTrip("New York", "USA", "North America",
            TripType.CITY_BREAK, TripStatus.COMPLETED,
            LocalDate.of(2023, 12, 20), LocalDate.of(2023, 12, 28), 8,
            new BigDecimal("2800.00"),
            "Pod 51 Hotel, Midtown",
            "With partner",
            9, "Christmas at Rockefeller, Brooklyn Bridge sunset, Met Museum",
            "Christmas in NYC is overrated tourist-wise but the lights and atmosphere were worth every penny.", admin);

        createTrip("Hallstatt", "Austria", "Europe",
            TripType.SKI, TripStatus.BOOKED,
            LocalDate.of(2026, 1, 24), LocalDate.of(2026, 1, 31), 7,
            new BigDecimal("1400.00"),
            "Apartment near Dachstein",
            "With friends",
            null, "Skiing at Dachstein West, lake views",
            "Squad trip with 5 friends. Splitting an apartment to save costs.", admin);

        createTrip("Kyoto", "Japan", "Asia",
            TripType.FOOD_TOUR, TripStatus.BUCKET_LIST,
            null, null, null,
            null,
            null,
            null,
            null, "Kaiseki dinner, sake tasting, ramen tour",
            "Want to do this when I have the time and budget. Spring or autumn ideally.", admin);

        createTrip("Banff", "Canada", "North America",
            TripType.HIKING, TripStatus.BUCKET_LIST,
            null, null, null,
            null,
            null,
            null,
            null, "Lake Louise, Moraine Lake, Plain of Six Glaciers",
            "On the bucket list since I saw photos on Instagram three years ago.", admin);
    }

    private void createTrip(
        String destination, String country, String continent,
        TripType type, TripStatus status,
        LocalDate startDate, LocalDate endDate, Integer durationDays,
        BigDecimal cost, String accommodation, String companions,
        Integer rating, String highlights, String notes, User addedBy
    ) {
        Trip t = new Trip();
        t.setDestination(destination);
        t.setCountry(country);
        t.setContinent(continent);
        t.setTripType(type);
        t.setStatus(status);
        t.setStartDate(startDate);
        t.setEndDate(endDate);
        t.setDurationDays(durationDays);
        t.setTotalCostEur(cost);
        t.setAccommodation(accommodation);
        t.setCompanions(companions);
        t.setRating(rating);
        t.setHighlights(highlights);
        t.setNotes(notes);
        t.setAddedBy(addedBy);
        tripRepository.save(t);
    }
}
