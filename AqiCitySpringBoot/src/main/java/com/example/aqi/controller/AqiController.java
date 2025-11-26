package com.example.aqi.controller;


import com.example.aqi.model.AqiRecord;
import com.example.aqi.repository.AqiRecordRepository;
import com.example.aqi.service.AqiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/aqi")
public class AqiController {


private final AqiService service;
private final AqiRecordRepository repo;


public AqiController(AqiService service, AqiRecordRepository repo) {
this.service = service;
this.repo = repo;
}


@GetMapping("/{city}")
public ResponseEntity<AqiRecord> fetchAndSave(@PathVariable String city) {
	try {
		AqiRecord saved = service.fetchAndSave(city);
		return ResponseEntity.ok(saved);
	}catch (Exception e) {
		return ResponseEntity.notFound().build();
	}


}


@GetMapping("/recent")
public ResponseEntity<List<AqiRecord>> recent() {
List<AqiRecord> all = repo.findAll();
return ResponseEntity.ok(all);
}
}