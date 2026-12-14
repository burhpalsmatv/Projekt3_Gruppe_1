package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.repo.ClientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    @Autowired
    private ClientRepo clientRepo;


    // Create
    public void createClient(String mail, String firstName, String lastName, String address, String phoneNo, String cprNo) {
        Client client = new Client(mail, firstName, lastName, address, phoneNo, cprNo);
        clientRepo.saveClient(client);
    }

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
