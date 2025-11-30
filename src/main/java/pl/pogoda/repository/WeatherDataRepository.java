package pl.pogoda.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import pl.pogoda.domain.Location;
import pl.pogoda.domain.WeatherData;

import java.time.LocalDateTime;

@RepositoryRestResource(collectionResourceRel = "weather-data", path = "weather-data")
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {

    Page<WeatherData> findByMeasurementTimeGreaterThanEqualAndLocation(
            LocalDateTime measurementTime,
            Location location,
            Pageable pageable);
}