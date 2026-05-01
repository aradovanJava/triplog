package hr.algebra.triplog.repository;

import hr.algebra.triplog.entity.Trip;
import hr.algebra.triplog.enums.TripStatus;
import hr.algebra.triplog.enums.TripType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    @Query("""
        SELECT t FROM Trip t
        WHERE (:query IS NULL OR LOWER(t.destination) LIKE LOWER(CONCAT('%', :query, '%'))
                              OR LOWER(t.country)     LIKE LOWER(CONCAT('%', :query, '%')))
          AND (:type IS NULL OR t.tripType = :type)
          AND (:status IS NULL OR t.status = :status)
          AND (:continent IS NULL OR LOWER(t.continent) LIKE LOWER(CONCAT('%', :continent, '%')))
        ORDER BY t.startDate DESC, t.createdAt DESC
        """)
    List<Trip> search(
        @Param("query") String query,
        @Param("type") TripType type,
        @Param("status") TripStatus status,
        @Param("continent") String continent
    );

    List<Trip> findAllByOrderByStartDateDescCreatedAtDesc();
}
