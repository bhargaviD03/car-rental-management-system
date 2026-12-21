package car.CarRental.Repository;

import car.CarRental.Entity.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface AdminRepository extends JpaRepository<AdminEntity,Integer> {
    Optional<AdminEntity> findByadminid(String adminid);

    Optional<AdminEntity> findByAdminidAndPassword(String adminid,String password);

}
