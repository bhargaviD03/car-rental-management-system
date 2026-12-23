package car.CarRental.Service;

import car.CarRental.DTO.CarrentalDto;
import car.CarRental.Entity.CarrentalEntity;

import java.util.List;

public interface CarrentalService {
    public CarrentalEntity AddCustomerLogic(CarrentalDto Dto);
    public List<CarrentalDto> DisplayLogic();
    public String UpdateDetails(CarrentalDto Dto);
}
