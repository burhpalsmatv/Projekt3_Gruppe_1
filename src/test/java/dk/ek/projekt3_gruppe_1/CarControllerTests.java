package dk.ek.projekt3_gruppe_1;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.service.CarService;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;
import static org.mockito.Mockito.*;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import static org.mockito.Mockito.*;

import java.util.Arrays;

import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = CarControllerTests.class)
@WebAppConfiguration
public class CarControllerTests {
    private MockMvc mockMvc;

    @MockitoBean
    private CarService carService;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Before
    public void setup() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(webApplicationContext).build();
    }

    @Test
    public void findAllCars() throws Exception{
        Car c1 = new Car(5, 69, "Morgan Motors", "Supersport 400", "Galaxy Blue", 4206967, 69000, 500, true);
        Car c2 = new Car(6, 70, "Ford", "Shelby Mustang", "Void Black", 1000000, 4500, 230, true);
        carService.createCar(c1);
        carService.createCar(c2);

        when(carService.getCars("all")).thenReturn(Arrays.asList(c1, c2));

        mockMvc.perform(get("/showCars"))
                .andExpect(status().isOk())
                .andExpect(view().name("showCars"))
                .andExpect(forwardedUrl("http://localhost:8080/showCars"))
                .andExpect(model().attribute("carList", hasSize(2)))
                .andExpect(model().attribute("carList", hasItem(
                        allOf(
                                hasProperty("vehicleNo", is(5)),
                                hasProperty("vin", is(69)),
                                hasProperty("brand", is("Morgan Motors")),
                                hasProperty("model", is("Supersport 400")),
                                hasProperty("color", is("Galaxy Blue")),
                                hasProperty("steelPrice", is(4206967)),
                                hasProperty("registryFee", is(69000)),
                                hasProperty("co2Emission", is(500)),
                                hasProperty("available", is(true))
                        )
                )))
                .andExpect(model().attribute("carList", hasItem(
                        allOf(
                                hasProperty("vehicleNo", is(6)),
                                hasProperty("vin", is(70)),
                                hasProperty("brand", is("Ford")),
                                hasProperty("model", is("Shelby Mustang")),
                                hasProperty("color", is("Void Black")),
                                hasProperty("steelPrice", is(1000000)),
                                hasProperty("registryFee", is(4500)),
                                hasProperty("co2Emission", is(230)),
                                hasProperty("available", is(true))
                        )
                )));

        verify(carService, times(1)).getCars("all");
        verifyNoMoreInteractions(carService);
    }
}
