package pl.pogoda.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather_data")
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime measurementTime;
    private Double temperature;
    private Double feelsLike;
    private Integer humidity;
    private Double pressure;
    private Double windSpeed;
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    public WeatherData() {}

    public Long getId() { return id; }

    public LocalDateTime getMeasurementTime() { return measurementTime; }
    public void setMeasurementTime(LocalDateTime measurementTime) { this.measurementTime = measurementTime; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }

}