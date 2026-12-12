package car_rental.controller;

import car_rental.dto.StateRequest;
import car_rental.entity.State;
import car_rental.service.StateService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/states")
public class StateController {

    private static final Logger logger =
            LoggerFactory.getLogger(StateController.class);

    private final StateService stateService;

    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    @PostMapping
    public ResponseEntity<State> addState(
            @Valid @RequestBody StateRequest request) {
        logger.info("Request to add state: {}", request.getName());
        ResponseEntity<State> response = ResponseEntity.ok(stateService.addState(request));
        logger.info("State add request completed with ID: {}", response.getBody() == null ? null : response.getBody().getId());
        return response;
    }

    @GetMapping
    public ResponseEntity<List<State>> getAllStates() {
        logger.info("Request to fetch all states");
        ResponseEntity<List<State>> response = ResponseEntity.ok(stateService.getAllStates());
        logger.info("Fetched {} state(s)", response.getBody() == null ? 0 : response.getBody().size());
        return response;
    }
}
