package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import dk.ek.projekt3_gruppe_1.repo.InvoiceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;

@Service
public class InvoiceService {

    @Autowired
    InvoiceRepo invoiceRepo;

    @Autowired
    CarService carService;

    @Autowired
    ClientService clientService;

    // Hvad er forskel på Invoice og Agreement???

    // Create
    public void createInvoice (Invoice invoice) {
        invoiceRepo.saveInvoice(invoice);
    }

    public boolean createAgreement(int clientId, int vehicleNo, LocalDate loanPeriodStart, LocalDate loanPeriodEnd) {

        if (! (clientService.doesClientIdExist(clientId) ) ) {
            return false;
        }

        Car car = carService.getCarByID(vehicleNo);

        if (car == null) {
            return false;
        }

        Invoice invoice = new Invoice();
        invoice.setClientId(clientId);
        invoice.setVehicleNo(vehicleNo);
        invoice.setVin(car.getVin());
        invoice.setLoanPeriodStart(loanPeriodStart);
        invoice.setLoanPeriodEnd(loanPeriodEnd);

        createInvoice(invoice);
        return true;
    }

    // Read
    public void getAllInvoices() {}

    public void getInvoiceById() {}

    // Update
    public void editInvoice() {}

    // Delete
    public void deleteInvoice() {}
}
