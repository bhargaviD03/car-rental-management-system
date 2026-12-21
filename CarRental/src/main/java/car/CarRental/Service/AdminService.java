package car.CarRental.Service;

import car.CarRental.DTO.AdminDto;
import car.CarRental.Entity.AdminEntity;
import car.CarRental.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository Repository;


    public String RegisterLogic(AdminDto Dto){
        AdminEntity data = new AdminEntity(Dto.getAdminid(), Dto.getRole(), Dto.getPassword());
        Repository.save(data);
        return "Data stored Successfully";
    }

    public boolean LoginLogic(AdminDto Dto){
        Optional<AdminEntity> check = Repository.findByAdminidAndPassword(Dto.getAdminid(), Dto.getPassword());
        return check.isPresent();
    }
}
