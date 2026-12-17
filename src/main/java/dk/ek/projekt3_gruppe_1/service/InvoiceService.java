package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import dk.ek.projekt3_gruppe_1.repo.InvoiceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepo invoiceRepo;

    @Autowired
    private CarService carService;

    @Autowired
    private ClientService clientService;

    // Create
    public void createInvoice (Invoice invoice) {
        invoiceRepo.saveInvoice(invoice);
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
