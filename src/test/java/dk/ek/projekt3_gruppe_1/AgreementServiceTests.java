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
                "Supersport 400", "Galaxy Blue",
                4206967.0F, 69000.0F, 500.0F, true, false);
        Agreement a = new Agreement(2, cl1.getClientId(), c1.getVin(), LocalDate.of(2002, 12, 12), LocalDate.of(2030, 12, 12), true);

        when(agreementRepo.isActive(a.getVin())).thenReturn(true);

        agreementService.saveAgreement(a);

        assertThat(a.isActive());

        verify(agreementRepo, times(1)).saveAgreement(a);
        verify(carService, times(1)).setIsActiveStatus(false, a.getVin());
    }
}