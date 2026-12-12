package dk.ek.projekt3_gruppe_1;

import dk.ek.projekt3_gruppe_1.controller.AgreementController;
import dk.ek.projekt3_gruppe_1.controller.BusinessController;
import dk.ek.projekt3_gruppe_1.controller.CarController;
import dk.ek.projekt3_gruppe_1.model.Agreement;
import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import dk.ek.projekt3_gruppe_1.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;


@WebMvcTest({CarController.class, AgreementController.class, BusinessController.class})
public class CarControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CarService carService;
    @MockitoBean
    private InvoiceService invoiceService;
    @MockitoBean
    ClientService clientService;
    @MockitoBean
    CarDamageService carDamageService;
    @MockitoBean
    AgreementService agreementService;
    @MockitoBean
    ConditionReportService conditionReportService;


    @Test
    public void updateCarActiveStatus() throws Exception {
        Client cl1 = new Client(2, "pulleyboy@yopmail.com", "Pulley", "Boy", "trækkerdrengenshjørne 69, 9990 skagen", "06942067", "0604206767");
        Car c1 = new Car(69, "Morgan Motors",
                "Supersport 400", "Galaxy Blue",
                4206967.0F, 69000.0F, 500.0F, true, false);
        Agreement a = new Agreement(2, cl1.getClientId(), c1.getVin(), LocalDate.of(2002, 12, 12), LocalDate.of(2030, 12, 12), true);

        when(carService.getCars("all")).thenReturn(Arrays.asList(c1));
        when(clientService.getClients("all")).thenReturn(Arrays.asList(cl1));
        when(agreementService.getAllAgreements()).thenReturn(Arrays.asList(a));

        mockMvc.perform(post("/postCreateAgreement").flashAttr("agreement", a))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/agreements"));

        verify(agreementService, times(1)).saveAgreement(a);
    }

    @Test
    public void sortCars() throws Exception {
        Client cl1 = new Client(3, "emmasaul@gmail.com", "Emma", "Saul", "hamstervej 69 2980 kokkedal", "123456789", "0803044424");
        Client cl2 = new Client(6, "pulleyboy@yopmail.com", "Pulley", "Boy", "trækkerdrengenshjørne 69, 9990 skagen", "06942067", "0604206767");

        Car c3 = new Car(69, "Morgan Motors",
                "Supersport 400", "Galaxy Blue",
                4206967.0F, 69000.0F, 500.0F, true, false);

        Car c4 = new Car(70, "Ford",
                "Shelby Mustang", "Void Black",
                1000000.0F, 4500.0F, 230.0F, true, false);

        Invoice i1 = new Invoice(4, 3, 70, LocalDate.of(2025, 12, 24), LocalDate.of(2027, 12, 24), 8000, 1000000, true);
        Invoice i2 = new Invoice(45, 6, 69, LocalDate.of(2025, 06, 20), LocalDate.of(2028, 06, 20), 10000, 250000, false);

        when(carService.sortedCarsListByDate("ascendingByPeriodEnd"))
                .thenReturn(Arrays.asList(c3, c4));

        when(clientService.getClients("all")).
                thenReturn(Arrays.asList(cl1, cl2));

        when(invoiceService.getAllInvoices())
                .thenReturn(Arrays.asList(i1, i2));

        mockMvc.perform(get("/sortCars").param("sorter", "ascendingByPeriodEnd"))
                .andExpect(status().isOk())
                .andExpect(view().name("car/showAllCars"))
                .andExpect(model().attribute("carList", hasSize(2)))

                .andExpect(model().attribute("carList", hasItem(
                        allOf(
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


        verify(carService, times(1)).sortedCarsListByDate("ascendingByPeriodEnd");
        verifyNoMoreInteractions(carService);
    }

    @Test
    public void findAllCars() throws Exception {

        Car c1 = new Car(69, "Morgan Motors",
                "Supersport 400", "Galaxy Blue",
                4206967.0F, 69000.0F, 500.0F, true, false);

        Car c2 = new Car(70, "Ford",
                "Shelby Mustang", "Void Black",
                1000000.0F, 4500.0F, 230.0F, true, false);

        when(carService.getCars("all"))
                .thenReturn(Arrays.asList(c1, c2));

        mockMvc.perform(get("/showAllCars"))
                .andExpect(status().isOk())
                .andExpect(view().name("car/showAllCars"))
                .andExpect(model().attribute("carList", hasSize(2)))

                .andExpect(model().attribute("carList", hasItem(
                        allOf(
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

    @Test
    public void businessCarsShowsAgreementsReturningOnSelectedDate() throws Exception {
        LocalDate returnDate = LocalDate.of(2026, 12, 12);
        Agreement agreement = new Agreement(7, 3, 69, LocalDate.of(2026, 12, 1), returnDate, true);

        when(agreementService.getAgreements("active")).thenReturn(Arrays.asList(agreement));
        when(carService.getCars("all")).thenReturn(Collections.emptyList());
        when(carService.getCars("available")).thenReturn(Collections.emptyList());
        when(carService.getCars("unavailable")).thenReturn(Collections.emptyList());
        when(carService.getCars("damaged")).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/business/cars").param("returnDate", "2026-12-12"))
                .andExpect(status().isOk())
                .andExpect(view().name("business/businessCar"))
                .andExpect(model().attribute("returnDate", returnDate))
                .andExpect(model().attribute("returnCount", 1))
                .andExpect(model().attribute("agreementsOnReturnDate", hasSize(1)));
    }
}
