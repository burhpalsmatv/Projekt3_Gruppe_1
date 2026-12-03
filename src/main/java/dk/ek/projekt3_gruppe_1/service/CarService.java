package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Damage;
import dk.ek.projekt3_gruppe_1.repo.CarRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor // This makes a car object testable with the service class (creates a constructor of CarService)

public class CarService {

    @Autowired
    private final CarRepo carRepo;

    // Create
    public void createCar(Car car){ //Skal den her ikke hedde saveCar(Car car) i stedet????????????? Man gemmer jo sin bil, eller er jeg mongo? - Mattie (Hvis jeg er mongo er beskeden fra valdemar)
        carRepo.saveCar(car);
    }

    // Read
    public List<Car> getCars(String filter) {

        if (filter == null) {
            filter = "all";
        }

        return carRepo.getCars(filter);
    }

    public Car getCarByID(int vehicleNo) {
        return carRepo.getCarByID(vehicleNo);
    }

    // Update
    public void editCar(Car car){
        carRepo.updateCar(car);
    }

    // Delete
    public void deleteCar(int vehicleNo) {
        carRepo.deleteCar(vehicleNo);
    }

}
