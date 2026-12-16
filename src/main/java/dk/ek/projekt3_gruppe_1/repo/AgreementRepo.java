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

    // Create
    public void saveAgreement(Agreement agreement) {
        String sql = "INSERT INTO agreement (clientId, vin, sum, loanPeriodStart, loanPeriodEnd, isActive) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, agreement.getClientId());
                    ps.setInt(2, agreement.getVin());
                    ps.setFloat(3, agreement.getSum());
                    ps.setDate(4, Date.valueOf(agreement.getLoanPeriodStart()));
                    ps.setDate(5, Date.valueOf(agreement.getLoanPeriodEnd()));
                    ps.setBoolean(6, agreement.isActive());
                    ps.executeUpdate();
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

        try (Connection con = dataSource.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet resultSet = ps.executeQuery()) {

            while (resultSet.next()) {
                Agreement agreement = new Agreement();

                agreement.setAgreementId(resultSet.getInt("agreementId"));
                agreement.setClientId(resultSet.getInt("clientId"));
                agreement.setVin(resultSet.getInt("vin"));
                agreement.setSum(resultSet.getFloat("sum"));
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
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, clientId);


            try (ResultSet resultSet = ps.executeQuery()) {

                while (resultSet.next()) {
                    Agreement agreement = new Agreement();

                    agreement.setAgreementId(resultSet.getInt("agreementId"));
                    agreement.setClientId(resultSet.getInt("clientId"));
                    agreement.setVin(resultSet.getInt("vin"));
                    agreement.setSum(resultSet.getFloat("sum"));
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
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, agreementId);


            try (ResultSet resultSet = ps.executeQuery()) {
                if (resultSet.next()) {
                    Agreement agreement = new Agreement();

                    agreement.setAgreementId(resultSet.getInt("agreementId"));
                    agreement.setClientId(resultSet.getInt("clientId"));
                    agreement.setVin(resultSet.getInt("vin"));
                    agreement.setSum(resultSet.getFloat("sum"));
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

    public boolean isActive(int vin) {
        String sql = "SELECT 1 FROM agreement WHERE vin = ? AND isActive = true";

        try (Connection con = dataSource.getConnection();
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


    // Update
    public void updateAgreement(Agreement agreement) {
        String sql = "UPDATE agreement SET clientId = ?, vin = ?, sum = ?, " +
                "loanPeriodStart = ?, loanPeriodEnd = ?, isActive = ? " +
                "WHERE agreementId = ?";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, agreement.getClientId());
                    ps.setInt(2, agreement.getVin());
                    ps.setFloat(3, agreement.getSum());
                    ps.setDate(4, Date.valueOf(agreement.getLoanPeriodStart()));
                    ps.setDate(5, Date.valueOf(agreement.getLoanPeriodEnd()));
                    ps.setBoolean(6, agreement.isActive());
                    ps.setInt(7, agreement.getAgreementId());
                    ps.executeUpdate();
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


    // Delete
    public void deleteAgreement(int agreementId) {
        String sql = "DELETE FROM agreement WHERE agreementId = ?";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, agreementId);
                    ps.executeUpdate();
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

}
