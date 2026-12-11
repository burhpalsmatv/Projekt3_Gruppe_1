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
    public void createClient() {}

    // Read
    public List<Client> getClients(String filter) {

        return clientRepo.getClients(filter);
    }


    public List<Client> getAllClients(String filter, String search) {

        return clientRepo.getClients(filter, search);
    }



    public Client getClientById(int clientId) {
        return clientRepo.getClientById(clientId);
    }

    public boolean doesClientIdExist(int clientId) {
        return clientRepo.doesClientIdExist(clientId);
    }

    // Update
    public void editClient() {}

    // Delete
    public void deleteClient() {}
}
