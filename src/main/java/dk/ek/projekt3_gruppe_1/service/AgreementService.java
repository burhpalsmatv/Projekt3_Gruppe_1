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

    public void saveAgreement(Agreement agreement) {
        agreementRepo.saveAgreement(agreement);
    }

    public List<Agreement> getAllAgreements() {
        return agreementRepo.getAllAgreements();
    }

    public Agreement getAgreementById(int agreementId) {
        return agreementRepo.getAgreementById(agreementId);
    }

    public void updateAgreement(Agreement agreement) {
        agreementRepo.updateAgreement(agreement);
    }

    public void deleteAgreement(int agreementId) {
        agreementRepo.deleteAgreement(agreementId);
    }
}
