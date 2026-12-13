
package car_rental.service;

import car_rental.dto.StateRequest;
import car_rental.entity.State;
import car_rental.repository.StateRepository;
import car_rental.repository.CityRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StateService {

    private static final Logger logger =
            LoggerFactory.getLogger(StateService.class);

    private final StateRepository stateRepository;
    private final CityRepository cityRepository;

    public StateService(
            StateRepository stateRepository,
            CityRepository cityRepository) {
        this.stateRepository = stateRepository;
        this.cityRepository = cityRepository;
    }

    public State addState(StateRequest request) {
        logger.info("Adding state: {}", request.getName());

        State state = new State();
        state.setName(request.getName());

        return stateRepository.save(state);
    }

    public List<State> getAllStates() {
        logger.info("Fetching all states");
        return stateRepository.findAll();
    }

    public State updateState(Long id, StateRequest request) {
        logger.info("Updating state: {}", id);

        State state = stateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "State not found"));

        state.setName(request.getName());

        return stateRepository.save(state);
    }

    public void deleteState(Long id) {
        logger.info("Deleting state: {}", id);

        State state = stateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "State not found"));

        if (!cityRepository.findByStateId(id).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete state because cities exist");
        }

        stateRepository.delete(state);
    }
}
