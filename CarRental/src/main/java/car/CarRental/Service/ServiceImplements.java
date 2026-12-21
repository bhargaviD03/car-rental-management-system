package car.CarRental.Service;

import car.CarRental.DTO.CarrentalDto;
import car.CarRental.Entity.CarrentalEntity;
import car.CarRental.Repository.CarrentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ServiceImplements implements CarrentalService {

    @Autowired
    private CarrentalRepository Repository;

    @Override
    public CarrentalEntity AddCustomerLogic(CarrentalDto Dto){
        CarrentalEntity saveData = new CarrentalEntity();
        saveData.setConsumername(Dto.getConsumername());
        saveData.setCarrentalprice(Dto.getCarrentalprice());
        saveData.setDistance(Dto.getDistance());
        saveData.setLocation(Dto.getLocation());
        saveData.setPersonalid(Dto.getPersonalid());
        saveData.setPhoneno(Dto.getPhoneno());
        saveData.setCarname(Dto.getCarname());
        saveData.setSeatsize(Dto.getSeatsize());
         return Repository.save(saveData);
    }

    @Override
    public List<CarrentalDto> DisplayLogic(){
        List<CarrentalEntity> getData = Repository.findAll();
        List<CarrentalDto> transfer = new ArrayList<>();
        for(CarrentalEntity datas:getData){
            CarrentalDto set = new CarrentalDto();
            set.setCarname(datas.getCarname());
            set.setCarrentalprice(datas.getCarrentalprice());
            set.setConsumername(datas.getConsumername());
            set.setDistance(datas.getDistance());
            set.setLocation(datas.getLocation());
            set.setPhoneno(datas.getPhoneno());
            set.setSeatsize(datas.getSeatsize());
            set.setPersonalid(datas.getPersonalid());
            set.setCarrentalid(datas.getCarrentalid());
             transfer.add(set);
        }
        return transfer;
    }
    

}
