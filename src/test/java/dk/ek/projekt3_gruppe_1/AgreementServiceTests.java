package dk.ek.projekt3_gruppe_1;

import dk.ek.projekt3_gruppe_1.model.Agreement;
import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.repo.AgreementRepo;
import dk.ek.projekt3_gruppe_1.service.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


@ExtendWith(MockitoExtension.class)
public class AgreementServiceTests {
    //ARRANGE
    @Mock
    private AgreementRepo agreementRepo;

    @Mock
    private CarService carService;

    @InjectMocks
    private AgreementService agreementService;

    @Test
    public void saveAgreementUpdatesCarAvailableStatus() {
        Client cl1 = new Client(2, "pulleyboy@yopmail.com", "Pulley", "Boy", "trækkerdrengenshjørne 69, 9990 skagen", "06942067", "0604206767");
        Car c1 = new Car(69, "Morgan Motors",
                "Supersport 400", "Galaxy Blue", true, false);
        Agreement a = new Agreement(2, cl1.getClientId(), c1.getVin(), 1000, LocalDate.of(2002, 12, 12), LocalDate.of(2030, 12, 12), true);

        when(agreementRepo.isActive(a.getVin())).thenReturn(true);

        agreementService.saveAgreement(a);

        assertThat(a.isActive());

        verify(agreementRepo, times(1)).saveAgreement(a);
        verify(carService, times(1)).setIsActiveStatus(false, a.getVin());
    }

    // Exception flow: end date before start date when creating agreement
    @Test
    public void saveAgreementThrowsExceptionWhenEndDateIsBeforeStartDate() {
        // ARRANGE
        Agreement invalidAgreement = new Agreement(3, 1, 5, 1000,
                LocalDate.of(2026, 6, 1),   // startdato
                LocalDate.of(2026, 1, 1),   // slutdato før startdato
                true);

        // ACT + ASSERT
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> agreementService.saveAgreement(invalidAgreement));

        assertEquals("Slutdatoen må ikke være før startdatoen.", exception.getMessage());

        verify(agreementRepo, never()).saveAgreement(invalidAgreement);
        verify(carService, never()).setIsActiveStatus(false, 1);
    }
}