package hr.algebra.triplog.entity;

import hr.algebra.triplog.enums.TripStatus;
import hr.algebra.triplog.enums.TripType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "trips")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String destination;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String country;

    @Size(max = 100)
    private String continent;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TripType tripType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TripStatus status;

    private LocalDate startDate;
    private LocalDate endDate;

    @Min(0) @Max(365)
    private Integer durationDays;

    @DecimalMin("0.00")
    @Column(precision = 10, scale = 2)
    private BigDecimal totalCostEur;

    @Size(max = 200)
    private String accommodation;

    @Size(max = 200)
    private String companions;

    @Min(1) @Max(10)
    private Integer rating;

    @Size(max = 300)
    @Column(length = 300)
    private String highlights;

    @Size(max = 2000)
    @Column(length = 2000)
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "added_by_id")
    private User addedBy;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId()                              { return id; }
    public void setId(Long id)                       { this.id = id; }
    public String getDestination()                   { return destination; }
    public void setDestination(String destination)   { this.destination = destination; }
    public String getCountry()                       { return country; }
    public void setCountry(String country)           { this.country = country; }
    public String getContinent()                     { return continent; }
    public void setContinent(String continent)       { this.continent = continent; }
    public TripType getTripType()                    { return tripType; }
    public void setTripType(TripType tripType)       { this.tripType = tripType; }
    public TripStatus getStatus()                    { return status; }
    public void setStatus(TripStatus status)         { this.status = status; }
    public LocalDate getStartDate()                  { return startDate; }
    public void setStartDate(LocalDate startDate)    { this.startDate = startDate; }
    public LocalDate getEndDate()                    { return endDate; }
    public void setEndDate(LocalDate endDate)        { this.endDate = endDate; }
    public Integer getDurationDays()                 { return durationDays; }
    public void setDurationDays(Integer d)           { this.durationDays = d; }
    public BigDecimal getTotalCostEur()              { return totalCostEur; }
    public void setTotalCostEur(BigDecimal cost)     { this.totalCostEur = cost; }
    public String getAccommodation()                 { return accommodation; }
    public void setAccommodation(String acc)         { this.accommodation = acc; }
    public String getCompanions()                    { return companions; }
    public void setCompanions(String companions)     { this.companions = companions; }
    public Integer getRating()                       { return rating; }
    public void setRating(Integer rating)            { this.rating = rating; }
    public String getHighlights()                    { return highlights; }
    public void setHighlights(String highlights)     { this.highlights = highlights; }
    public String getNotes()                         { return notes; }
    public void setNotes(String notes)               { this.notes = notes; }
    public User getAddedBy()                         { return addedBy; }
    public void setAddedBy(User addedBy)             { this.addedBy = addedBy; }
    public LocalDateTime getCreatedAt()              { return createdAt; }
    public void setCreatedAt(LocalDateTime t)        { this.createdAt = t; }
    public LocalDateTime getUpdatedAt()              { return updatedAt; }
    public void setUpdatedAt(LocalDateTime t)        { this.updatedAt = t; }
}
