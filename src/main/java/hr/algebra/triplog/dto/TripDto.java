package hr.algebra.triplog.dto;

import hr.algebra.triplog.entity.Trip;
import hr.algebra.triplog.enums.TripStatus;
import hr.algebra.triplog.enums.TripType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "Travel trip data transfer object")
public record TripDto(

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    Long id,

    @NotBlank @Size(max = 200)
    @Schema(description = "Destination city or region", example = "Lisbon")
    String destination,

    @NotBlank @Size(max = 100)
    @Schema(description = "Country", example = "Portugal")
    String country,

    @Size(max = 100)
    @Schema(description = "Continent", example = "Europe")
    String continent,

    @NotNull
    @Schema(description = "Type of trip")
    TripType tripType,

    @NotNull
    @Schema(description = "Trip status")
    TripStatus status,

    @Schema(description = "Start date of the trip", example = "2025-08-15")
    LocalDate startDate,

    @Schema(description = "End date of the trip", example = "2025-08-22")
    LocalDate endDate,

    @Min(0) @Max(365)
    @Schema(description = "Duration in days", example = "7")
    Integer durationDays,

    @DecimalMin("0.00")
    @Schema(description = "Total cost in EUR", example = "850.00")
    BigDecimal totalCostEur,

    @Size(max = 200)
    @Schema(description = "Accommodation details", example = "Selina Lisbon Secret Garden")
    String accommodation,

    @Size(max = 200)
    @Schema(description = "Travel companions", example = "Solo / with partner / friends")
    String companions,

    @Min(1) @Max(10)
    @Schema(description = "Personal rating from 1 to 10", example = "9")
    Integer rating,

    @Size(max = 300)
    @Schema(description = "Trip highlights", example = "Tram 28 ride, Belem pastries, Time Out Market")
    String highlights,

    @Size(max = 2000)
    @Schema(description = "Detailed notes and memories")
    String notes,

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    String addedBy,

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    LocalDateTime createdAt,

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    LocalDateTime updatedAt
) {
    public static TripDto from(Trip t) {
        return new TripDto(
            t.getId(),
            t.getDestination(),
            t.getCountry(),
            t.getContinent(),
            t.getTripType(),
            t.getStatus(),
            t.getStartDate(),
            t.getEndDate(),
            t.getDurationDays(),
            t.getTotalCostEur(),
            t.getAccommodation(),
            t.getCompanions(),
            t.getRating(),
            t.getHighlights(),
            t.getNotes(),
            t.getAddedBy() != null ? t.getAddedBy().getUsername() : null,
            t.getCreatedAt(),
            t.getUpdatedAt()
        );
    }

    public void applyTo(Trip t) {
        t.setDestination(destination);
        t.setCountry(country);
        t.setContinent(continent);
        t.setTripType(tripType);
        t.setStatus(status);
        t.setStartDate(startDate);
        t.setEndDate(endDate);
        t.setDurationDays(durationDays);
        t.setTotalCostEur(totalCostEur);
        t.setAccommodation(accommodation);
        t.setCompanions(companions);
        t.setRating(rating);
        t.setHighlights(highlights);
        t.setNotes(notes);
    }
}
