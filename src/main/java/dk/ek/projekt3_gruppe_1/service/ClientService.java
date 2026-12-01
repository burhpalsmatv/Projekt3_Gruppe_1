package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.repo.ClientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    @Autowired
    ClientRepo clientRepo;


    // Create

    // Read
    public List<Client> getAllClients() {
        return clientRepo.getAllClients();
    }

    public Client getClient(int clientId) {
        return clientRepo.getClient(clientId);
    }

    public boolean doesClientIdExist(int clientId) {
        return clientRepo.doesClientIdExist(clientId);
    }

    // Update

    // Delete
}
