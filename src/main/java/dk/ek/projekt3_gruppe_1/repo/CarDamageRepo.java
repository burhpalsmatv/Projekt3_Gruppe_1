package dk.ek.projekt3_gruppe_1.repo;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.CarDamage;
import dk.ek.projekt3_gruppe_1.model.ConditionReport;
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

    public List<CarDamage> getCarDamagesByVin(int vin) {
        List<CarDamage> listOfCarDamages = new ArrayList<>();

        String sql = "SELECT carDamage.*, damage.title AS damageTitle FROM carDamage "
                + "JOIN damage ON carDamage.damageId = damage.damageId "
                + "WHERE carDamage.vin = ? AND carDamage.active = true";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, vin);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    CarDamage carDamage = new CarDamage();
                    carDamage.setVin(resultSet.getInt("vin"));
                    carDamage.setConditionReportId(resultSet.getInt("conditionRepId"));
                    carDamage.setDamageId(resultSet.getInt("damageId"));
                    carDamage.setDamageTitle(resultSet.getString("damageTitle"));
                    carDamage.setComment(resultSet.getString("comment"));
                    carDamage.setActive(resultSet.getBoolean("active"));


                    listOfCarDamages.add(carDamage);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfCarDamages;
    }

    // Create
    public void saveCarDamage(CarDamage carDamage) {

        if (carDamage.getComment() == null || carDamage.getComment().isBlank()) {
            carDamage.setComment("");
        }

        String sql = "INSERT INTO carDamage(vin, conditionRepId, damageId, comment, active)"
                + " VALUES(?, ?, ?, ?, ?)";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setInt(1, carDamage.getVin());
                    statement.setInt(2, carDamage.getConditionReportId());
                    statement.setInt(3, carDamage.getDamageId());
                    statement.setString(4, carDamage.getComment());
                    statement.setBoolean(5, carDamage.getActive());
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
    public List<Damage> getDamagesOnConditionReport(ConditionReport conditionReport) {
        List<Damage> listOfDamages = new ArrayList<>();
        String sql = "SELECT carDamage.damageId, damage.title "
                + "FROM carDamage "
                + "JOIN damage ON carDamage.damageId = damage.damageId "
                + "WHERE carDamage.conditionRepId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, conditionReport.getConditionReportId());

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    Damage damage = new Damage();
                    damage.setDamageId(resultSet.getInt("damageId"));
                    damage.setTitle(resultSet.getString("title"));

                    listOfDamages.add(damage);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfDamages;
    }

    public String getCommentOnCarDamage(Car car, ConditionReport conditionReport, int damageId) {
        String comment = "";
        String sql = "SELECT comment FROM carDamage WHERE vin = ? AND conditionRepId = ? AND damageId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, car.getVin());
            statement.setInt(2, conditionReport.getConditionReportId());
            statement.setInt(3, damageId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    comment = resultSet.getString("comment");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return comment;
    }

    public List<String> getCommentsOnDamages(int damageId) {
        List<String> listOfComments = new ArrayList<>();
        String sql = "SELECT comment FROM carDamage WHERE damageId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, damageId);

            try(ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    String comment = (resultSet.getString("comment"));
                    listOfComments.add(comment);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfComments;
    }

    public boolean hasDamages(int vin) {
        String sql = "SELECT 1 FROM carDamage WHERE vin = ? AND active = true";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, vin);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Could not find car with vehicleNo: " + vin + " ", e);
        }

    }

    // Update
    public void deactivateCarDamage(int vin, int conditionReportId, int damageId) {
        String sql = "UPDATE carDamage SET active = false WHERE vin = ? AND conditionRepId = ? AND damageId = ? AND active = true";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setInt(1, vin);
                    statement.setInt(2, conditionReportId);
                    statement.setInt(3, damageId);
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

    public void deactiveAllDamagesOnConditionReport(ConditionReport conditionReport) {
        String sql = "UPDATE carDamage SET active = false WHERE conditionRepId = ? AND active = true";
        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setInt(1, conditionReport.getConditionReportId());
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

    // Delete
}