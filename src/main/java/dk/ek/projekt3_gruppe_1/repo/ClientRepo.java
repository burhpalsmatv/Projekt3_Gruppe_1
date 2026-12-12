package dk.ek.projekt3_gruppe_1.repo;


import dk.ek.projekt3_gruppe_1.model.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ClientRepo {


    @Autowired
    private DataSource dataSource;

    // Create

    public void saveClient(Client client) {
        String sql = "INSERT INTO client(mail, firstName, lastName, address, phoneNo, cprNo)"
                + " VALUES(?, ?, ?, ?, ?, ?)";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setString(1, client.getMail());
                    statement.setString(2, client.getFirstName());
                    statement.setString(3, client.getLastName());
                    statement.setString(4, client.getAddress());
                    statement.setString(5, client.getPhoneNo());
                    statement.setString(6, client.getCprNo());
                    statement.executeUpdate();
                }
                con.commit();
            } catch (Exception e) {
                con.rollback();
                throw new RuntimeException(e);
            } finally {
                con.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Read

    public List<Client> getClients(String filter) {

        List<Client> listOfClients = new ArrayList<>();
        String filterResult = "";

        if (filter == null) { // Tjek for null før switch case
            filter = "all";
        }

        switch (filter) {

            case "all":
                filterResult = "";
                break;

            case "male":
                filterResult = " WHERE CAST(RIGHT(cprNo, 1) AS UNSIGNED) % 2 = 1";
                break;

            case "female":
                filterResult = " WHERE CAST(RIGHT(cprNo, 1) AS UNSIGNED) % 2 = 0";
                break;

            default:
                filterResult = "";
                break;
        }

        String sql = "SELECT * FROM client" + filterResult;

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Client client = new Client();
                client.setClientId(resultSet.getInt("clientId"));
                client.setMail(resultSet.getString("mail"));
                client.setFirstName(resultSet.getString("firstName"));
                client.setLastName(resultSet.getString("lastName"));
                client.setAddress(resultSet.getString("address"));
                client.setPhoneNo(resultSet.getString("phoneNo"));
                client.setCprNo(resultSet.getString("cprNo"));

                listOfClients.add(client);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfClients;
    }

    public List<Client> getClients(String filter, String search){
        List<Client> listOfClients = new ArrayList<>();

        if(filter == null){
            filter = "all";
        }

        StringBuilder sql = new StringBuilder("SELECT * FROM client WHERE 1=1");

        if (filter.equals("male")) {
            sql.append(" AND CAST(RIGHT(cprNo, 1) AS UNSIGNED) % 2 = 1");
        } else if (filter.equals("female")) {
            sql.append(" AND CAST(RIGHT(cprNo, 1) AS UNSIGNED) % 2 = 0");
        }

        if (search != null && !search.isBlank()) {
            sql.append(" AND (firstName LIKE ? OR lastName LIKE ?)");
        }

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql.toString())) {

            if (search != null && !search.isBlank()) {
                String searchValue = "%" + search + "%";

                statement.setString(1, searchValue);
                statement.setString(2, searchValue);
            }

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    Client client = new Client();
                    client.setClientId(resultSet.getInt("clientId"));
                    client.setMail(resultSet.getString("mail"));
                    client.setFirstName(resultSet.getString("firstName"));
                    client.setLastName(resultSet.getString("lastName"));
                    client.setAddress(resultSet.getString("address"));
                    client.setPhoneNo(resultSet.getString("phoneNo"));
                    client.setCprNo(resultSet.getString("cprNo"));

                    listOfClients.add(client);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfClients;
    }

    public Client getClientById(int clientId) {
        String sql = "SELECT * FROM client WHERE clientId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, clientId);

            try (ResultSet resultSet = ps.executeQuery()) {
                if (resultSet.next()) {
                    Client client = new Client();
                    client.setClientId(resultSet.getInt("clientId"));
                    client.setMail(resultSet.getString("mail"));
                    client.setFirstName(resultSet.getString("firstName"));
                    client.setLastName(resultSet.getString("lastName"));
                    client.setAddress(resultSet.getString("address"));
                    client.setPhoneNo(resultSet.getString("phoneNo"));
                    client.setCprNo(resultSet.getString("cprNo"));

                    return client;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public boolean doesClientIdExist(int clientId) {
        String sql = "SELECT clientId FROM client WHERE clientId = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, clientId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not find client with clientId: " + clientId + " ", e);
        }
    }
}
