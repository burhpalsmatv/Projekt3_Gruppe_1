package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Agreement;
import dk.ek.projekt3_gruppe_1.repo.AgreementRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgreementService {

    @Autowired
    private AgreementRepo agreementRepo;

    @Autowired
    private CarService carService;

    // Create
    public void saveAgreement(Agreement agreement) {
        validateAgreement(agreement);
        agreement.setActive(true);
        agreementRepo.saveAgreement(agreement);
        carService.setIsActiveStatus(!agreementRepo.isActive(agreement.getVin()), agreement.getVin());
    }


    // Read
    public List<Agreement> getAllAgreements() {
        return agreementRepo.getAgreements("");
    }

    public List<Agreement> getAgreements(String condition) {
        return agreementRepo.getAgreements(condition);
    }

    public Agreement getAgreementById(int agreementId) {

        return agreementRepo.getAgreementById(agreementId);
    }

    public List<Agreement> getAgreementsByClientId(int clientId){
        return agreementRepo.getAgreementByClientId(clientId);
    }

    public int getTotalAgreementsByClientId(int clientId){
        return agreementRepo.getAgreementByClientId(clientId).size();
    }



    // Update
    public void updateAgreement(Agreement agreement) {
        validateAgreement(agreement);
        agreementRepo.updateAgreement(agreement);
    }


    // Delete
    public void deleteAgreement(int agreementId) {
        agreementRepo.deleteAgreement(agreementId);
    }


    // Extra
    private void validateAgreement(Agreement agreement) {

        if (agreement.getClientId() <= 0) {
            throw new IllegalArgumentException("Du skal vælge en kunde.");
        }

        if (agreement.getVin() <= 0) {
            throw new IllegalArgumentException("Du skal vælge en bil.");
        }

        if (agreement.getLoanPeriodStart() == null || agreement.getLoanPeriodEnd() == null) {
            throw new IllegalArgumentException("Du skal vælge både startdato og slutdato.");
        }

        if (agreement.getLoanPeriodEnd().isBefore(agreement.getLoanPeriodStart())) {
            throw new IllegalArgumentException("Slutdatoen må ikke være før startdatoen.");
        }

    }

}
