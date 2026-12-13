
package car_rental.controller;

import car_rental.entity.State;
import car_rental.entity.City;
import car_rental.entity.Car;
import car_rental.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/states")
    public ResponseEntity<List<State>> getAllStates() {
        return ResponseEntity.ok(userService.getAllStates());
    }

    @GetMapping("/states/{stateId}/cities")
    public ResponseEntity<List<City>> getCitiesByState(
            @PathVariable Long stateId) {
        return ResponseEntity.ok(userService.getCitiesByState(stateId));
    }

    @GetMapping("/cities/{cityId}/cars")
    public ResponseEntity<List<Car>> getAvailableCarsByCity(
            @PathVariable Long cityId) {
        return ResponseEntity.ok(userService.getAvailableCarsByCity(cityId));
    }

    @GetMapping("/cars/{carId}")
    public ResponseEntity<Car> getCarById(
            @PathVariable Long carId) {
        return ResponseEntity.ok(userService.getCarById(carId));
    }
}
