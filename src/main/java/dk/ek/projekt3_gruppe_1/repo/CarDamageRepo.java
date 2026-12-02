package dk.ek.projekt3_gruppe_1.repo;

import dk.ek.projekt3_gruppe_1.model.CarDamage;
import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.model.Damage;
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
public class CarDamageRepo {

    @Autowired
    DataSource dataSource;

    // Create
    public void saveCarDamage(CarDamage carDamage) {

        if (carDamage.getComment().isBlank()) {
            carDamage.setComment("");
        }

        String sql = "INSERT INTO carDamage(vehicleNo, conditionRepId, damageId, comment)"
                + "VALUES(?, ?, ?, ?)";

        try(Connection con = dataSource.getConnection();
            PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setInt(1, carDamage.getVehicleNo());
            statement.setInt(2, carDamage.getConditionReportId());
            statement.setInt(3, carDamage.getDamageId());
            statement.setString(4, carDamage.getComment());

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // Read
    public List<Damage> getDamagesOnVehicle(int vehicleNo) {
        List<Damage> listOfDamages = new ArrayList<>();
        String sql = "SELECT * FROM carDamage WHERE vehicleNo = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            statement.setInt(1, vehicleNo);

            while (resultSet.next()) {
                Damage damage = new Damage();
                damage.setDamageId(resultSet.getInt("damageId"));
                damage.setPrice(resultSet.getDouble("price"));

                listOfDamages.add(damage);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfDamages;
    }

    public List<Damage> getDamagesOnConditionReport(int conditionReportId) {
        List<Damage> listOfDamages = new ArrayList<>();
        String sql = "SELECT * FROM carDamage WHERE conditionRepId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            statement.setInt(1, conditionReportId);

            while (resultSet.next()) {
                Damage damage = new Damage();
                damage.setDamageId(resultSet.getInt("damageId"));
                damage.setPrice(resultSet.getDouble("price"));

                listOfDamages.add(damage);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfDamages;
    }

    public List<String> getCommentsOnDamages(int damageId) {
        List<String> listOfComments = new ArrayList<>();
        String sql = "SELECT comment FROM carDamage WHERE damageId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            statement.setInt(1, damageId);

            while (resultSet.next()) {
                String comment = (resultSet.getString("comment"));
                listOfComments.add(comment);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfComments;
    }

    // Update

    // Delete
}