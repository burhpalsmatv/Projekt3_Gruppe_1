package dk.ek.projekt3_gruppe_1;

import dk.ek.projekt3_gruppe_1.controller.CarController;
import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.service.CarService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.Mockito.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;


@WebMvcTest(CarController.class)
public class CarControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CarService carService;

    @Test
    public void findAllCars() throws Exception {

        Car c1 = new Car(5, 69, "Morgan Motors",
                "Supersport 400", "Galaxy Blue",
                4206967.0F, 69000.0F, 500.0F, true, false);

        Car c2 = new Car(6, 70, "Ford",
                "Shelby Mustang", "Void Black",
                1000000.0F, 4500.0F, 230.0F, true, false);

        when(carService.getCars("all"))
                .thenReturn(Arrays.asList(c1, c2));

        mockMvc.perform(get("/showCars"))
                .andExpect(status().isOk())
                .andExpect(view().name("showCars"))
                .andExpect(model().attribute("carList", hasSize(2)))

                .andExpect(model().attribute("carList", hasItem(
                        allOf(
                                hasProperty("vehicleNo", is(5)),
                                hasProperty("vin", is(69)),
                                hasProperty("brand", is("Morgan Motors")),
                                hasProperty("model", is("Supersport 400")),
                                hasProperty("color", is("Galaxy Blue")),
                                hasProperty("steelPrice", is(4206967.0F)),
                                hasProperty("registryPrice", is(69000.0F)),
                                hasProperty("co2Emission", is(500.0F)),
                                hasProperty("available", is(true)),
                                hasProperty("damaged", is(false))
                        )
                )))

                .andExpect(model().attribute("carList", hasItem(
                        allOf(
                                hasProperty("vehicleNo", is(6)),
                                hasProperty("vin", is(70)),
                                hasProperty("brand", is("Ford")),
                                hasProperty("model", is("Shelby Mustang")),
                                hasProperty("color", is("Void Black")),
                                hasProperty("steelPrice", is(1000000.0F)),
                                hasProperty("registryPrice", is(4500.0F)),
                                hasProperty("co2Emission", is(230.0F)),
                                hasProperty("available", is(true)),
                                hasProperty("damaged", is(false))
                        )
                )));

        verify(carService, times(1)).getCars("all");
        verifyNoMoreInteractions(carService);
    }
}
