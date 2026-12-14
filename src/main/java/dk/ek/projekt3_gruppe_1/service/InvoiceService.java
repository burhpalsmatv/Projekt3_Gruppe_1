package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.model.ConditionReport;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import dk.ek.projekt3_gruppe_1.repo.InvoiceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepo invoiceRepo;

    @Autowired
    private CarService carService;

    @Autowired
    private ClientService clientService;

    // Hvad er forskel på Invoice og Agreement??? <- invoice&clients er en faktura, agreement er lejekontrakt

    // Create
    public void createInvoice (Invoice invoice) {
        invoiceRepo.saveInvoice(invoice);
    }

    public boolean createAgreement(int clientId, int vin, LocalDate loanPeriodStart, LocalDate loanPeriodEnd) {

        if (! (clientService.doesClientIdExist(clientId) ) ) {
            return false;
        }

        Car car = carService.getCarByID(vin);

        if (car == null) {
            return false;
        }

        Invoice invoice = new Invoice();
        invoice.setClientId(clientId);
        invoice.setVin(vin);
        invoice.setVin(car.getVin());
        invoice.setLoanPeriodStart(loanPeriodStart);
        invoice.setLoanPeriodEnd(loanPeriodEnd);

        createInvoice(invoice);
        return true;
    }

    // Read
    public List<Invoice> getAllInvoices() {
        return invoiceRepo.getAllInvoices();
    }

    public Invoice getInvoiceById(int invoiceId) {
        return invoiceRepo.getInvoiceById(invoiceId);
    }

    public Client getConnectedClientOnInvoice(Invoice invoice) {
        return clientService.getClientById(invoice.getClientId());
    }

    // Update
    public void updateInvoicePaid(Invoice invoice) {
        invoiceRepo.updateInvoicePaid(invoice);
    }

    // Delete
    public void deleteInvoice(int invoiceId) {
        invoiceRepo.deleteInvoice(invoiceId);
    }
}
