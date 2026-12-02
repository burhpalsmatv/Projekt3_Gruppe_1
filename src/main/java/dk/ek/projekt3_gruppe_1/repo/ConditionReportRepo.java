package dk.ek.projekt3_gruppe_1.repo;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.model.ConditionReport;
import dk.ek.projekt3_gruppe_1.model.Invoice;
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
public class ConditionReportRepo {

    @Autowired
    private DataSource dataSource;

    // Create
    public void saveConditionReport(ConditionReport conditionReport) {
        String sql = "INSERT INTO conditionRep(clientId, userId, vehicleNo, vin)"
                + "VALUES(?, ?, ?, ?)";

        try(Connection con = dataSource.getConnection();
            PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setInt(1, conditionReport.getClientId());
            statement.setInt(2, conditionReport.getUserId());
            statement.setInt(3, conditionReport.getVehicleNo());
            statement.setInt(4, conditionReport.getVin());

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Read
    public List<ConditionReport> getAllConditionReports() {
        List<ConditionReport> listOfConditionReports = new ArrayList<>();
        String sql = "SELECT * FROM conditionRep";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while(resultSet.next()) {
                ConditionReport conditionReport = new ConditionReport();
                conditionReport.setConditionRepId(resultSet.getInt("conditionRepId"));
                conditionReport.setClientId(resultSet.getInt("clientId"));
                conditionReport.setUserId(resultSet.getInt("userId"));
                conditionReport.setVehicleNo(resultSet.getInt("vehicleNo"));
                conditionReport.setVin(resultSet.getInt("vin"));

                listOfConditionReports.add(conditionReport);
            }
        } catch (SQLException e) {
            throw new RuntimeException();
        }
        return listOfConditionReports;
    }

    public ConditionReport getConditionReportById(int conditionReportId) {
        String sql = "SELECT * FROM conditionRep WHERE conditionRepId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, conditionReportId);

            try (ResultSet resultSet = ps.executeQuery()) {
                if (resultSet.next()) {
                    ConditionReport conditionReport = new ConditionReport();

                    conditionReport.setConditionRepId(resultSet.getInt("conditionRepId"));
                    conditionReport.setClientId(resultSet.getInt("clientId"));
                    conditionReport.setUserId(resultSet.getInt("userId"));
                    conditionReport.setVehicleNo(resultSet.getInt("vehicleNo"));
                    conditionReport.setVin(resultSet.getInt("vin"));

                    return conditionReport;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    // Update

    // Delete

}
