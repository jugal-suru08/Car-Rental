
package car_rental.repository;

import car_rental.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {

    List<Car> findByCityId(Long cityId);

    List<Car> findByCityIdAndAvailableTrue(Long cityId);
}
