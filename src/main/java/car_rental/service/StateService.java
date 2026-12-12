package car_rental.service;

import car_rental.dto.StateRequest;
import car_rental.entity.State;
import car_rental.repository.StateRepository;

import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class StateService {

    private static final Logger logger =
            LoggerFactory.getLogger(StateService.class);

    private final StateRepository stateRepository;

    public StateService(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    public State addState(StateRequest request) {

        logger.info("Adding state: {}", request.getName());

        State state = new State();
        state.setName(request.getName());

        State savedState;
        try {
            savedState = stateRepository.save(state);
        } catch (RuntimeException ex) {
            logger.error("Unexpected failure while adding state", ex);
            throw ex;
        }

        logger.info("State added successfully with ID: {}", savedState.getId());
        return savedState;
    }

    public List<State> getAllStates() {
        logger.info("Fetching all states");
        List<State> states;
        try {
            states = stateRepository.findAll();
        } catch (RuntimeException ex) {
            logger.error("Unexpected failure while fetching states", ex);
            throw ex;
        }

        logger.info("Fetched {} state(s)", states.size());
        return states;
    }
}
