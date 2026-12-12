package car_rental.service;

import car_rental.dto.CityRequest;
import car_rental.entity.City;
import car_rental.entity.State;
import car_rental.repository.CityRepository;
import car_rental.repository.StateRepository;

import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class CityService {

    private static final Logger logger =
            LoggerFactory.getLogger(CityService.class);

    private final CityRepository cityRepository;
    private final StateRepository stateRepository;

    public CityService(
            CityRepository cityRepository,
            StateRepository stateRepository) {
        this.cityRepository = cityRepository;
        this.stateRepository = stateRepository;
    }

    public City addCity(CityRequest request) {

        logger.info("Adding city: {} for state ID: {}", request.getName(), request.getStateId());

        State state = stateRepository.findById(request.getStateId())
                .orElseThrow(() -> {
                    logger.warn("State not found with ID: {}", request.getStateId());
                    return new RuntimeException("State not found");
                });

        City city = new City();
        city.setName(request.getName());
        city.setState(state);

        City savedCity;
        try {
            savedCity = cityRepository.save(city);
        } catch (RuntimeException ex) {
            logger.error("Unexpected failure while adding city", ex);
            throw ex;
        }

        logger.info("City added successfully with ID: {}", savedCity.getId());
        return savedCity;
    }

    public List<City> getCitiesByState(Long stateId) {
        logger.info("Fetching cities for state ID: {}", stateId);
        List<City> cities;
        try {
            cities = cityRepository.findByStateId(stateId);
        } catch (RuntimeException ex) {
            logger.error("Unexpected failure while fetching cities for state ID: {}", stateId, ex);
            throw ex;
        }

        if (cities.isEmpty()) {
            logger.warn("No cities found for state ID: {}", stateId);
        }
        logger.info("Fetched {} city/cities for state ID: {}", cities.size(), stateId);
        return cities;
    }
}
