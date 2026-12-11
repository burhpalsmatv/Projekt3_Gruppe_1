package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.repo.CarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService{

    @Autowired
    private CarRepo carRepo;

    // Create
    public void createCar(Car car){
        carRepo.saveCar(car);
    }

    // Read
    public List<Car> getCars(String filter) {

        if (filter == null) {
            filter = "all";
        }

        return carRepo.getCars(filter);
    }

    public List<Car> sortedCarsListByDate(String sorter){
        if (sorter == null) {
            sorter = "default";
        }
        return carRepo.listOfCarByDate(sorter);
    }

    public Car getCarByID(int vin) {
        return carRepo.getCarByID(vin);
    }

    // Update
    public void editCar(int vin, String brand, String model, String color, float steelPrice, float registryFee, float co2Emission, boolean available, boolean damaged){
        carRepo.updateCar(vin, brand, model, color, steelPrice, registryFee, co2Emission, available, damaged);
    }

    // Delete
    public void deleteCar(int vin) {
        carRepo.deleteCar(vin);
    }

    public void setDamagedStatus(boolean b, int vin) {
        carRepo.setDamaged(b, vin);
    }

    public void setIsActiveStatus(boolean b, int vin) {
        carRepo.setActiveStatus(b, vin);
    }
}
