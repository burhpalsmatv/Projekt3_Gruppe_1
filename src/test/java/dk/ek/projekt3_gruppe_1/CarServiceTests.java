package dk.ek.projekt3_gruppe_1;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.repo.CarRepo;
import dk.ek.projekt3_gruppe_1.service.CarService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class CarServiceTests {
    //ARRANGE
    @Mock
    private Car car;

    @Mock
    private CarRepo carRepo;

    @InjectMocks
    private CarService carService;

    @Test
    void saveCar(){
        //ACT
        Car car = new Car(5, 69, "Morgan Motors", "Supersport 400", "Galaxy Blue", 4206967, 69000, 500, true, false);
        carService.createCar(car);
        when(carRepo.getCarByID(5)).thenReturn(car);

        //ASSERT
        assertThat(carRepo.getCarByID(5));
    }
}
