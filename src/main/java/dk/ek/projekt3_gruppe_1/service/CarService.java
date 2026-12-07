package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Damage;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import dk.ek.projekt3_gruppe_1.repo.CarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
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

    public LinkedHashMap<Car, Invoice> sortedCarsMapByDate (String sorter){
        if (sorter == null) {
            sorter = "default";
        }
        return carRepo.mapOfCarByDate(sorter);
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
