package car_rental.service;

import car_rental.dto.CarRequest;
import car_rental.entity.Car;
import car_rental.entity.City;
import car_rental.repository.CarRepository;
import car_rental.repository.CityRepository;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class CarService {

    private static final Logger logger =
            LoggerFactory.getLogger(CarService.class);

    private final CarRepository carRepository;
    private final CityRepository cityRepository;

    public CarService(
            CarRepository carRepository,
            CityRepository cityRepository) {
        this.carRepository = carRepository;
        this.cityRepository = cityRepository;
    }

    public Car addCar(CarRequest request) {

        logger.info("Adding car with brand: {} for city ID: {}", request.getBrand(), request.getCityId());

        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> {
                    logger.warn("City not found with ID: {}", request.getCityId());
                    return new RuntimeException("City not found");
                });

        Car car = new Car();
        car.setBrand(request.getBrand());
        car.setModel(request.getModel());
        car.setPricePerDay(request.getPricePerDay());
        car.setFuelType(request.getFuelType());
        car.setTransmission(request.getTransmission());
        car.setSeatingCapacity(request.getSeatingCapacity());
        car.setCity(city);

        Car savedCar;
        try {
            savedCar = carRepository.save(car);
        } catch (RuntimeException ex) {
            logger.error("Unexpected failure while adding car", ex);
            throw ex;
        }

        logger.info("Car added successfully with ID: {}", savedCar.getId());
        return savedCar;
    }

    public Car updateCar(Long id, CarRequest request) {

        logger.info("Updating car with ID: {}", id);

        Car car = carRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Car not found with ID: {}", id);
                    return new RuntimeException("Car not found");
                });

        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> {
                    logger.warn("City not found with ID: {}", request.getCityId());
                    return new RuntimeException("City not found");
                });

        car.setBrand(request.getBrand());
        car.setModel(request.getModel());
        car.setPricePerDay(request.getPricePerDay());
        car.setFuelType(request.getFuelType());
        car.setTransmission(request.getTransmission());
        car.setSeatingCapacity(request.getSeatingCapacity());
        car.setCity(city);

        Car updatedCar;
        try {
            updatedCar = carRepository.save(car);
        } catch (RuntimeException ex) {
            logger.error("Unexpected failure while updating car with ID: {}", id, ex);
            throw ex;
        }

        logger.info("Car updated successfully with ID: {}", id);
        return updatedCar;
    }

    public void deleteCar(Long id) {

        logger.info("Deleting car with ID: {}", id);

        Car car = carRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Car not found with ID: {}", id);
                    return new RuntimeException("Car not found");
                });

        try {
            carRepository.delete(car);
        } catch (RuntimeException ex) {
            logger.error("Unexpected failure while deleting car with ID: {}", id, ex);
            throw ex;
        }

        logger.info("Car deleted successfully with ID: {}", id);
    }

    public List<Car> getCarsByCity(Long cityId) {
        logger.info("Fetching available cars for city ID: {}", cityId);
        List<Car> cars;
        try {
            cars = carRepository.findByCityIdAndAvailableTrue(cityId);
        } catch (RuntimeException ex) {
            logger.error("Unexpected failure while fetching cars for city ID: {}", cityId, ex);
            throw ex;
        }

        if (cars.isEmpty()) {
            logger.warn("No available cars found for city ID: {}", cityId);
        }
        logger.info("Fetched {} available car(s) for city ID: {}", cars.size(), cityId);
        return cars;
    }

    public Car getCarById(Long id) {

        logger.info("Fetching car with ID: {}", id);

        return carRepository.findById(id)
                .map(car -> {
                    logger.info("Car found successfully with ID: {}", id);
                    return car;
                })
                .orElseThrow(() -> {
                    logger.warn("Car not found with ID: {}", id);
                    return new RuntimeException("Car not found");
                });
    }
}
