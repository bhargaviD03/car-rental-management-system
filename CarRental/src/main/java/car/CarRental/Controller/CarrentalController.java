package car.CarRental.Controller;

import car.CarRental.DTO.CarrentalDto;
import car.CarRental.Entity.CarrentalEntity;
import car.CarRental.Service.CarrentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/carrental")
public class CarrentalController {

    @Autowired
    private CarrentalService Service;

    @PostMapping("/add")
    public CarrentalEntity addDetails(@RequestBody CarrentalDto Dto){
        return Service.AddCustomerLogic(Dto);
    }

    @GetMapping("/list")
    public List<CarrentalDto> displaylogic(){
        return Service.DisplayLogic();
    }
}
