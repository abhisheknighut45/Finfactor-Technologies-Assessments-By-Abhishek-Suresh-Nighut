package com.example.aqi.model;


import jakarta.persistence.*;
import java.time.Instant;


@Entity
@Table(name = "aqi_records")
public class AqiRecord {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String city;
private Integer aqi;
private String dominantPollutant;
private Double pm25;
private Double pm10;
private Double temperature;
private Instant timeObserved;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public Integer getAqi() {
	return aqi;
}
public void setAqi(Integer aqi) {
	this.aqi = aqi;
}
public String getDominantPollutant() {
	return dominantPollutant;
}
public void setDominantPollutant(String dominantPollutant) {
	this.dominantPollutant = dominantPollutant;
}
public Double getPm25() {
	return pm25;
}
public void setPm25(Double pm25) {
	this.pm25 = pm25;
}
public Double getPm10() {
	return pm10;
}
public void setPm10(Double pm10) {
	this.pm10 = pm10;
}
public Double getTemperature() {
	return temperature;
}
public void setTemperature(Double temperature) {
	this.temperature = temperature;
}
public Instant getTimeObserved() {
	return timeObserved;
}
public void setTimeObserved(Instant timeObserved) {
	this.timeObserved = timeObserved;
}


// getters and setters
}