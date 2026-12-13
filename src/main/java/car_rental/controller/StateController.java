
package car_rental.controller;

import car_rental.dto.StateRequest;
import car_rental.entity.State;
import car_rental.service.StateService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/states")
public class StateController {

    private final StateService stateService;

    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    @PostMapping
    public ResponseEntity<State> addState(
            @Valid @RequestBody StateRequest request) {

        return ResponseEntity.status(201)
                .body(stateService.addState(request));
    }

    @GetMapping
    public ResponseEntity<List<State>> getAllStates() {

        return ResponseEntity.ok(stateService.getAllStates());
    }

    @PutMapping("/{id}")
    public ResponseEntity<State> updateState(
            @PathVariable Long id,
            @Valid @RequestBody StateRequest request) {

        return ResponseEntity.ok(stateService.updateState(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteState(@PathVariable Long id) {

        stateService.deleteState(id);

        return ResponseEntity.noContent().build();
    }
}
