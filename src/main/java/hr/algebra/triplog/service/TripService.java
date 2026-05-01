package hr.algebra.triplog.service;

import hr.algebra.triplog.dto.TripDto;
import hr.algebra.triplog.entity.Trip;
import hr.algebra.triplog.entity.User;
import hr.algebra.triplog.enums.TripStatus;
import hr.algebra.triplog.enums.TripType;
import hr.algebra.triplog.repository.TripRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TripService {

    private final TripRepository tripRepository;

    public TripService(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    public List<TripDto> findAll() {
        return tripRepository.findAllByOrderByStartDateDescCreatedAtDesc()
            .stream()
            .map(TripDto::from)
            .toList();
    }

    public TripDto findById(Long id) {
        return tripRepository.findById(id)
            .map(TripDto::from)
            .orElseThrow(() -> new NoSuchElementException("Trip not found: " + id));
    }

    public List<TripDto> search(String query, TripType type, TripStatus status, String continent) {
        String nq = (query != null && query.isBlank()) ? null : query;
        String nc = (continent != null && continent.isBlank()) ? null : continent;
        return tripRepository.search(nq, type, status, nc)
            .stream()
            .map(TripDto::from)
            .toList();
    }

    @Transactional
    public TripDto create(TripDto dto, User creator) {
        Trip trip = new Trip();
        dto.applyTo(trip);
        trip.setAddedBy(creator);
        return TripDto.from(tripRepository.save(trip));
    }

    @Transactional
    public TripDto update(Long id, TripDto dto) {
        Trip trip = tripRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Trip not found: " + id));
        dto.applyTo(trip);
        return TripDto.from(tripRepository.save(trip));
    }

    @Transactional
    public void delete(Long id) {
        if (!tripRepository.existsById(id)) {
            throw new NoSuchElementException("Trip not found: " + id);
        }
        tripRepository.deleteById(id);
    }
}
