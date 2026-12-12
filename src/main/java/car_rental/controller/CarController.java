package car_rental.controller;

import car_rental.dto.CarRequest;
import car_rental.entity.Car;
import car_rental.service.CarService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private static final Logger logger =
            LoggerFactory.getLogger(CarController.class);

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping
    public ResponseEntity<Car> addCar(
            @Valid @RequestBody CarRequest request) {
        logger.info("Request to add car with brand: {} for city ID: {}", request.getBrand(), request.getCityId());
        ResponseEntity<Car> response = ResponseEntity.ok(carService.addCar(request));
        logger.info("Car add request completed with ID: {}", response.getBody() == null ? null : response.getBody().getId());
        return response;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Car> updateCar(
            @PathVariable Long id,
            @Valid @RequestBody CarRequest request) {
        logger.info("Request to update car with ID: {}", id);
        ResponseEntity<Car> response = ResponseEntity.ok(carService.updateCar(id, request));
        logger.info("Car update request completed with ID: {}", id);
        return response;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        logger.info("Request to delete car with ID: {}", id);
        carService.deleteCar(id);
        logger.info("Car delete request completed with ID: {}", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Car>> getCarsByCity(
            @RequestParam Long cityId) {
        logger.info("Request to fetch cars for city ID: {}", cityId);
        ResponseEntity<List<Car>> response = ResponseEntity.ok(carService.getCarsByCity(cityId));
        logger.info("Fetched {} car(s) for city ID: {}", response.getBody() == null ? 0 : response.getBody().size(), cityId);
        return response;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable Long id) {
        logger.info("Request to fetch car with ID: {}", id);
        ResponseEntity<Car> response = ResponseEntity.ok(carService.getCarById(id));
        logger.info("Car fetch request completed with ID: {}", id);
        return response;
    }
}
