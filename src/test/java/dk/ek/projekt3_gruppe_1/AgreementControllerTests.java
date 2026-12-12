package dk.ek.projekt3_gruppe_1;

import dk.ek.projekt3_gruppe_1.controller.AgreementController;
import dk.ek.projekt3_gruppe_1.controller.CarController;
import dk.ek.projekt3_gruppe_1.controller.CarDamageController;
import dk.ek.projekt3_gruppe_1.model.Agreement;
import dk.ek.projekt3_gruppe_1.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.time.LocalDate;
import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest({AgreementController.class, CarController.class, CarDamageController.class})
public class AgreementControllerTests {

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private AgreementService agreementService;
    @MockitoBean
    private ClientService clientService;
    @MockitoBean
    private CarService carService;
    @MockitoBean
    private InvoiceService invoiceService;
    @MockitoBean
    private ConditionReportService conditionReportService;
    @MockitoBean
    private CarDamageService carDamageService;

    @Test
    public void showAgreements() throws Exception {

        Agreement a1 = new Agreement();
        a1.setAgreementId(1);
        a1.setClientId(3);
        a1.setVin(79);
        a1.setLoanPeriodStart(LocalDate.of(2026, 1, 1));
        a1.setLoanPeriodEnd(LocalDate.of(2026, 12, 31));
        a1.setActive(true);

        Agreement a2 = new Agreement();
        a2.setAgreementId(2);
        a2.setClientId(4);
        a2.setVin(80);
        a2.setLoanPeriodStart(LocalDate.of(2026, 5, 1));
        a2.setLoanPeriodEnd(LocalDate.of(2027, 11, 30));
        a2.setActive(false);

        when(agreementService.getAllAgreements()).thenReturn(Arrays.asList(a1, a2));

        mockMvc.perform(get("/agreements"))
                .andExpect(status().isOk())
                .andExpect(view().name("agreement/showAllAgreements"))
                .andExpect(model().attribute("agreements", org.hamcrest.Matchers.hasSize(2)))
                .andExpect(model().attributeExists("clients"))
                .andExpect(model().attributeExists("cars"));

        verify(agreementService, times(1)).getAllAgreements();
    }

    @Test
    public void createAgreement() throws Exception {

        mockMvc.perform(post("/postCreateAgreement")
                        .param("clientId", "3")
                        .param("vin", "79")
                        .param("loanPeriodStart", "2026-01-01")
                        .param("loanPeriodEnd", "2026-12-31")
                        .param("active", "true"))

                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/agreements"));

        verify(agreementService, times(1)).saveAgreement(any(Agreement.class));

    }


}
