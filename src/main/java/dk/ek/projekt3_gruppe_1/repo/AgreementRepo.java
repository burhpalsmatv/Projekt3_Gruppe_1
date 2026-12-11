package dk.ek.projekt3_gruppe_1.repo;

import dk.ek.projekt3_gruppe_1.model.Agreement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AgreementRepo {
    @Autowired
    private DataSource dataSource;

    public void saveAgreement (Agreement agreement){
        String sql = "INSERT INTO agreement (clientId, vin, loanPeriodStart, loanPeriodEnd, isActive) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)){

            statement.setInt(1, agreement.getClientId());
            statement.setInt(2, agreement.getVin());
            statement.setDate(3, Date.valueOf(agreement.getLoanPeriodStart()));
            statement.setDate(4, Date.valueOf(agreement.getLoanPeriodEnd()));
            statement.setBoolean(5, agreement.isActive());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Agreement> getAgreements(String condition) {
        List<Agreement> listOfAgreements = new ArrayList<>();
        String conditionResult = "";

        if (condition == null) {
            condition = "all";
        }

        switch (condition) {
            case "all":
                conditionResult = "";
                break;
            case "active":
                conditionResult = " WHERE isActive IS TRUE";
                break;
            case "notactive":
                conditionResult = " WHERE isActive IS FALSE";
                break;
            default:
                conditionResult = "";
                break;
        }

        String sql = "SELECT * FROM agreement" + conditionResult;

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Agreement agreement = new Agreement();

                agreement.setAgreementId(resultSet.getInt("agreementId"));
                agreement.setClientId(resultSet.getInt("clientId"));
                agreement.setVin(resultSet.getInt("vin"));
                agreement.setLoanPeriodStart(resultSet.getDate("loanPeriodStart").toLocalDate());
                agreement.setLoanPeriodEnd(resultSet.getDate("loanPeriodEnd").toLocalDate());
                agreement.setActive(resultSet.getBoolean("isActive"));

                listOfAgreements.add(agreement);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfAgreements;
    }

    public List<Agreement> getAgreementByClientId(int clientId) {
        List<Agreement> listOfAgreements = new ArrayList<>();

        String sql = "SELECT * FROM agreement WHERE clientId=?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, clientId);


            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    Agreement agreement = new Agreement();

                    agreement.setAgreementId(resultSet.getInt("agreementId"));
                    agreement.setClientId(resultSet.getInt("clientId"));
                    agreement.setVin(resultSet.getInt("vin"));
                    agreement.setLoanPeriodStart(resultSet.getDate("loanPeriodStart").toLocalDate());
                    agreement.setLoanPeriodEnd(resultSet.getDate("loanPeriodEnd").toLocalDate());
                    agreement.setActive(resultSet.getBoolean("isActive"));

                    listOfAgreements.add(agreement);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfAgreements;

    }

    public Agreement getAgreementById(int agreementId) {
        String sql = "SELECT * FROM agreement WHERE agreementID=?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, agreementId);


            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Agreement agreement = new Agreement();

                    agreement.setAgreementId(resultSet.getInt("agreementId"));
                    agreement.setClientId(resultSet.getInt("clientId"));
                    agreement.setVin(resultSet.getInt("vin"));
                    agreement.setLoanPeriodStart(resultSet.getDate("loanPeriodStart").toLocalDate());
                    agreement.setLoanPeriodEnd(resultSet.getDate("loanPeriodEnd").toLocalDate());
                    agreement.setActive(resultSet.getBoolean("isActive"));

                    return agreement;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;

    }



    public void updateAgreement (Agreement agreement) {
        String sql = "UPDATE agreement SET clientId = ?, vin = ?, " +
                "loanPeriodStart = ?, loanPeriodEnd = ?, isActive = ? " +
                "WHERE agreementId = ?";

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, agreement.getClientId());
            statement.setInt(2, agreement.getVin());
            statement.setDate(3, Date.valueOf(agreement.getLoanPeriodStart()));
            statement.setDate(4, Date.valueOf(agreement.getLoanPeriodEnd()));
            statement.setBoolean(5, agreement.isActive());
            statement.setInt(6, agreement.getAgreementId());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteAgreement(int agreementId) {
        String sql = "DELETE FROM agreement WHERE agreementId = ?";

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, agreementId);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isActive(int vin) {
         String sql = "SELECT 1 FROM agreement WHERE vin = ? AND isActive = true";

         try(Connection con = dataSource.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
             ps.setInt(1, vin);
             try (ResultSet rs = ps.executeQuery()) {
                 return rs.next();
             }
         } catch (SQLException e) {
             e.printStackTrace();
             throw new IllegalStateException("Could not find car with vehicleNo: " + vin + " ", e);
         }
    }
}
