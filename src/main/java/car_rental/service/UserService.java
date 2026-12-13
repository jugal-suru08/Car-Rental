
package car_rental.service;

import car_rental.entity.State;
import car_rental.entity.City;
import car_rental.entity.Car;
import car_rental.repository.StateRepository;
import car_rental.repository.CityRepository;
import car_rental.repository.CarRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final StateRepository stateRepository;
    private final CityRepository cityRepository;
    private final CarRepository carRepository;

    public UserService(
            StateRepository stateRepository,
            CityRepository cityRepository,
            CarRepository carRepository) {
        this.stateRepository = stateRepository;
        this.cityRepository = cityRepository;
        this.carRepository = carRepository;
    }

    public List<State> getAllStates() {
        return stateRepository.findAll();
    }

    public List<City> getCitiesByState(Long stateId) {

        if (!stateRepository.existsById(stateId)) {
            throw new RuntimeException("State not found");
        }

        return cityRepository.findByStateId(stateId);
    }

    public List<Car> getAvailableCarsByCity(Long cityId) {

        if (!cityRepository.existsById(cityId)) {
            throw new RuntimeException("City not found");
        }

        return carRepository.findByCityIdAndAvailableTrue(cityId);
    }

    public Car getCarById(Long carId) {

        return carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));
    }
}
