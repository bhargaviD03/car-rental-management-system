package car.CarRental.Controller;

import car.CarRental.DTO.AdminDto;
import car.CarRental.Entity.AdminEntity;
import car.CarRental.Repository.AdminRepository;
import car.CarRental.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private AdminService Service;

    @Autowired
    private AdminRepository Repository;


    @PostMapping("/register")
    public String registerLogic(@RequestBody AdminDto Dto) {
        Optional<AdminEntity> find = Repository.findByadminid(Dto.getAdminid());
        if (find.isPresent()) {
            return "This admin id "+Dto.getAdminid()+" is already stored";
        } else {
            return Service.RegisterLogic(Dto);
        } 
    }


    @PostMapping("/login")
    public String loginApi(@RequestBody AdminDto Dto){
        boolean result = Service.LoginLogic(Dto);
        if(result){
            return "Login successful";
        }else{
            return "Login failed";
        }
    }
}
