package dk.ek.projekt3_gruppe_1;

import dk.ek.projekt3_gruppe_1.controller.ClientController;
import dk.ek.projekt3_gruppe_1.model.Agreement;
import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.service.AgreementService;
import dk.ek.projekt3_gruppe_1.service.ClientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClientController.class)
public class ClientControllerTests {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClientService clientService;

    @MockitoBean
    private AgreementService agreementService;

    @Test
    public void showClientHistory() throws Exception{

        Client client = new Client();
        client.setClientId(2);
        client.setFirstName("Nadine");
        client.setLastName("Horani");

        Agreement agreement1 = new Agreement();
        agreement1.setAgreementId(1);
        agreement1.setClientId(2);
        agreement1.setVin(50);
        agreement1.setLoanPeriodStart(LocalDate.of(2026, 1, 1));
        agreement1.setLoanPeriodEnd(LocalDate.of(2026, 12, 1));
        agreement1.setActive(true);

        Agreement agreement2 = new Agreement();
        agreement2.setAgreementId(2);
        agreement2.setClientId(2);
        agreement2.setVin(51);
        agreement2.setLoanPeriodStart(LocalDate.of(2026, 1, 3));
        agreement2.setLoanPeriodEnd(LocalDate.of(2026, 1, 9));
        agreement2.setActive(true);

        when(clientService.getClientById(2)).thenReturn(client);
        when(agreementService.getAgreementsByClientId(2)).thenReturn(Arrays.asList(agreement1, agreement2));
        when(agreementService.getTotalAgreementsByClientId(2)).thenReturn(2);

        mockMvc.perform(get("/showClient").param("clientId", "2"))
        .andExpect(status().isOk())
                .andExpect(view().name("invoice&clients/showClient"))
                .andExpect(model().attributeExists("client"))
                .andExpect(model().attribute("agreementList",
                        org.hamcrest.Matchers.hasSize(2)))
                .andExpect(model().attribute("totalAgreements", 2));

        verify(agreementService, times(1)).getAgreementsByClientId(2);
        verify(agreementService, times(1)).getTotalAgreementsByClientId(2);

    }
}
