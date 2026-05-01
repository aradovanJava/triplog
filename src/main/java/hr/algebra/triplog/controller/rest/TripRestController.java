package hr.algebra.triplog.controller.rest;

import hr.algebra.triplog.dto.TripDto;
import hr.algebra.triplog.entity.User;
import hr.algebra.triplog.enums.TripStatus;
import hr.algebra.triplog.enums.TripType;
import hr.algebra.triplog.service.TripService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/trips")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Trips", description = "Trip CRUD and search")
public class TripRestController {

    private final TripService tripService;

    public TripRestController(TripService tripService) {
        this.tripService = tripService;
    }

    @GetMapping
    @Operation(summary = "Get all trips")
    public ResponseEntity<List<TripDto>> getAll() {
        return ResponseEntity.ok(tripService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a single trip by ID")
    public ResponseEntity<TripDto> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(tripService.findById(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    @Operation(summary = "Search trips by destination, type, status or continent")
    public ResponseEntity<List<TripDto>> search(
        @RequestParam(required = false) String query,
        @RequestParam(required = false) TripType type,
        @RequestParam(required = false) TripStatus status,
        @RequestParam(required = false) String continent
    ) {
        return ResponseEntity.ok(tripService.search(query, type, status, continent));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Log a new trip (admin only)")
    public ResponseEntity<TripDto> create(
        @Valid @RequestBody TripDto dto,
        @AuthenticationPrincipal User currentUser
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tripService.create(dto, currentUser));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update a trip (admin only)")
    public ResponseEntity<TripDto> update(
        @PathVariable Long id,
        @Valid @RequestBody TripDto dto
    ) {
        try {
            return ResponseEntity.ok(tripService.update(id, dto));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a trip (admin only)")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            tripService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
