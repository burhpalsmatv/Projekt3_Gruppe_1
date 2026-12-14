package dk.ek.projekt3_gruppe_1;

import dk.ek.projekt3_gruppe_1.controller.CarDamageController;
import dk.ek.projekt3_gruppe_1.model.CarDamage;
import dk.ek.projekt3_gruppe_1.repo.CarDamageRepo;
import dk.ek.projekt3_gruppe_1.repo.CarRepo;
import dk.ek.projekt3_gruppe_1.service.CarDamageService;
import dk.ek.projekt3_gruppe_1.service.CarService;
import dk.ek.projekt3_gruppe_1.service.ConditionReportService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

@WebMvcTest(CarDamageController.class)
@Import({CarDamageService.class, CarService.class})
class CarDamageControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CarDamageRepo carDamageRepo;

    @MockitoBean
    private CarRepo carRepo;

    @MockitoBean
    private ConditionReportService conditionReportService;

    @Test
    void addingDamageToCarSavesDamageAndMarksCarAsDamaged() throws Exception {
        int vin = 5;
        int conditionReportId = 12;
        int damageId = 1;
        when(carDamageRepo.hasDamages(vin)).thenReturn(true);

        // post request that submits/adds an entry in the cardamage table 
        mockMvc.perform(post("/addDamages")
                        .param("vin", String.valueOf(vin))
                        .param("conditionReportId", String.valueOf(conditionReportId))
                        .param("listOfAddedDamagesById", String.valueOf(damageId))
                        .param("listOfComments", ""))
                .andExpect(redirectedUrl("/conditionReport"));


        //capture the entry 
        ArgumentCaptor<CarDamage> damageCaptor = ArgumentCaptor.forClass(CarDamage.class);
        verify(carDamageRepo).saveCarDamage(damageCaptor.capture());
        //retrieve the entry
        CarDamage savedDamage = damageCaptor.getValue();
        //evaluate entry
        assertEquals(vin, savedDamage.getVin());
        assertEquals(conditionReportId, savedDamage.getConditionReportId());
        assertEquals(damageId, savedDamage.getDamageId());
        assertTrue(savedDamage.getActive());
        verify(carRepo).setDamaged(true, vin);
    }
}
