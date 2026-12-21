package car.CarRental.Repository;

import car.CarRental.Entity.CarrentalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarrentalRepository extends JpaRepository<CarrentalEntity,Integer> {
    Optional<CarrentalEntity> findByCarrentalid(int carrentalid);
}
