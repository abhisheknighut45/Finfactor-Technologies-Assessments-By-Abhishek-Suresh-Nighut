package com.example.aqi.service;

import com.example.aqi.model.AqiRecord;
import com.example.aqi.repository.AqiRecordRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import java.util.Map;

@Service
public class AqiService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final AqiRecordRepository repo;

    @Value("${aqi.api.url}")
    private String apiUrl;

    @Value("${aqi.api.token}")
    private String apiToken;

    public AqiService(AqiRecordRepository repo) {
        this.repo = repo;
    }

    @SuppressWarnings("unchecked")
    public AqiRecord fetchAndSave(String city) {
        String url = String.format(apiUrl, city, apiToken);
        Map<String, Object> resp = restTemplate.getForObject(url, Map.class);

        if (resp == null || !"ok".equals(resp.get("status"))) {
            throw new RuntimeException("AQI API error or empty response");
        }

        Map<String, Object> data = (Map<String, Object>) resp.get("data");
        System.out.println("**************************************************");
        System.out.println(data);
        System.out.println("**************************************************");
        Integer aqi = (Integer) data.get("aqi");
        String dominentpol = (String) data.get("dominentpol");

        Map<String, Object> iaqi = (Map<String, Object>) data.get("iaqi");
        Double pm25 = getIaqiValueAsDouble(iaqi, "pm25");
        Double pm10 = getIaqiValueAsDouble(iaqi, "pm10");
        Double temp = getIaqiValueAsDouble(iaqi, "t");

        Map<String, Object> time = (Map<String, Object>) data.get("time");
        Instant instant = parseIsoTime((String) time.get("iso"));

        Map<String, Object> cityObj = (Map<String, Object>) data.get("city");
        String cityName = (String) cityObj.get("name");

        AqiRecord record = new AqiRecord();
        record.setCity(cityName);
        record.setAqi(aqi);
        record.setDominantPollutant(dominentpol);
        record.setPm25(pm25);
        record.setPm10(pm10);
        record.setTemperature(temp);
        record.setTimeObserved(instant);

        return repo.save(record);
}
    private Instant parseIsoTime(String iso) {
    	if (iso == null) return Instant.now();
    	try {
    	return OffsetDateTime.parse(iso).toInstant();
    	} catch (DateTimeParseException e) {
    	return Instant.now();
    	}
    	}


    	private Double getIaqiValueAsDouble(Map<String, Object> iaqi, String key) {
    	if (iaqi == null) return null;
    	Object o = iaqi.get(key);
    	if (o instanceof Map) {
    	Object v = ((Map<?, ?>) o).get("v");
    	if (v instanceof Number) return ((Number) v).doubleValue();
    	try { return Double.valueOf(String.valueOf(v)); } catch (Exception ex) { return null; }
    	}
    	return null;
    	}
    	}