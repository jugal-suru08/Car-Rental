package car_rental.controller;

import car_rental.dto.CityRequest;
import car_rental.entity.City;
import car_rental.service.CityService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    private static final Logger logger =
            LoggerFactory.getLogger(CityController.class);

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @PostMapping
    public ResponseEntity<City> addCity(
            @Valid @RequestBody CityRequest request) {
        logger.info("Request to add city: {} for state ID: {}", request.getName(), request.getStateId());
        ResponseEntity<City> response = ResponseEntity.ok(cityService.addCity(request));
        logger.info("City add request completed with ID: {}", response.getBody() == null ? null : response.getBody().getId());
        return response;
    }

    @GetMapping
    public ResponseEntity<List<City>> getCitiesByState(
            @RequestParam Long stateId) {
        logger.info("Request to fetch cities for state ID: {}", stateId);
        ResponseEntity<List<City>> response = ResponseEntity.ok(cityService.getCitiesByState(stateId));
        logger.info("Fetched {} city/cities for state ID: {}", response.getBody() == null ? 0 : response.getBody().size(), stateId);
        return response;
    }
}
