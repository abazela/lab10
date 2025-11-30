package pl.pogoda.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import pl.pogoda.domain.Location;

import java.util.Optional;

@RepositoryRestResource(collectionResourceRel = "locations", path = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

    Page<Location> findByCountryIgnoreCase(String country, Pageable pageable);

    Optional<Location> findByCityNameIgnoreCase(String cityName);
}