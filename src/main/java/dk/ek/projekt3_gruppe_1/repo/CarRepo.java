package dk.ek.projekt3_gruppe_1.repo;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

@Repository
public class CarRepo {

    @Autowired
    private DataSource dataSource;


    // Create
    public void saveCar(Car car) {
        String sql = "INSERT INTO car(vin, brand, model, color, steelPrice, registryFee, co2Emission, available, damaged)"
                + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setInt(1, car.getVin());
                    statement.setString(2, car.getBrand());
                    statement.setString(3, car.getModel());
                    statement.setString(4, car.getColor());
                    statement.setFloat(5, car.getSteelPrice());
                    statement.setFloat(6, car.getRegistryPrice());
                    statement.setFloat(7, car.getCo2Emission());
                    statement.setBoolean(8, car.isAvailable());
                    statement.setBoolean(9, car.isDamaged());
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
    public List<Car> getCars(String filter) {

        List<Car> listOfCars = new ArrayList<>();
        String filterResult = "";

        if (filter == null) { // Tjek for null før switch case
            filter = "all";
        }

        switch (filter) {
            // Switch case er til at undgå SQL injection, og så vi ikke blir hacket.
            // Man kan kun vælge mellem 3 muligheder lige nu, og det er i en dropdown (Se damageAndRepair.html og CarController ("/damageAndRepair") ) )
            case "all":
                filterResult = "";
                break;

            case "available":
                filterResult = " WHERE available IS TRUE";
                break;

            case "unavailable":
                filterResult = " WHERE available IS FALSE";
                break;
            case "unavailableAndNotDamaged":
                filterResult = " WHERE available IS FALSE AND damaged IS NOT TRUE";
                break;

            case "damaged":
                filterResult = " WHERE damaged IS TRUE";
                break;

            default: // Ved ikke hvad gør, intelliJ foreslog. lol
                filterResult = "";
                break;
        }

        String sql = "SELECT * FROM car" + filterResult;

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Car car = new Car();
                car.setVin(resultSet.getInt("vin"));
                car.setBrand(resultSet.getString("brand"));
                car.setModel(resultSet.getString("model"));
                car.setColor(resultSet.getString("color"));
                car.setSteelPrice(resultSet.getFloat("steelPrice"));
                car.setRegistryPrice(resultSet.getInt("registryFee"));
                car.setCo2Emission(resultSet.getInt("co2Emission"));
                car.setAvailable(resultSet.getBoolean("available"));
                car.setDamaged(resultSet.getBoolean("damaged"));

                listOfCars.add(car);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfCars;
    }

    public List<Car> listOfCarByDate(String sorter) {
        LinkedHashMap<Car, Invoice> mapOfCars = new LinkedHashMap<>();

        String sorterResult = "";

        if (sorter == null) {
            sorter = "default";
        }

        switch (sorter) {
            case "default":
                sorterResult = "";
                break;

            case "ascendingByPeriodStart":
                sorterResult = " ORDER BY loanPeriodStart ASC";
                break;
            case "decendingByPeriodStart":
                sorterResult = " ORDER BY loanPeriodStart DESC";
                break;
            case "ascendingByPeriodEnd":
                sorterResult = " ORDER BY loanPeriodEnd ASC";
                break;
            case "decendingByPeriodEnd":
                sorterResult = " ORDER BY loanPeriodEnd DESC";
        }

        String sql = "SELECT car.vin, brand, model, color, steelPrice, registryFee, co2Emission, available, invoice.loanPeriodStart, invoice.loanPeriodEnd FROM car INNER JOIN invoice ON invoice.vin = car.vin"
                + sorterResult;

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Car car = new Car();
                car.setVin(resultSet.getInt("vin"));
                car.setBrand(resultSet.getString("brand"));
                car.setModel(resultSet.getString("model"));
                car.setColor(resultSet.getString("color"));
                car.setSteelPrice(resultSet.getFloat("steelPrice"));
                car.setRegistryPrice(resultSet.getInt("registryFee"));
                car.setCo2Emission(resultSet.getInt("co2Emission"));
                car.setAvailable(resultSet.getBoolean("available"));

                Invoice invoice = new Invoice();
                invoice.setLoanPeriodStart(resultSet.getDate("loanPeriodStart").toLocalDate());
                invoice.setLoanPeriodEnd(resultSet.getDate("loanPeriodEnd").toLocalDate());

                mapOfCars.put(car, invoice);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        List<Car> listOfCars = new ArrayList<>(mapOfCars.keySet());
        return listOfCars;
    }

    // This is a midlertidig metode. Delete it when the real one is added
    public Car getCarByID(int vin) {

        String sql = "SELECT * FROM car WHERE vin = ?";

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, vin);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                Car car = new Car();

                car.setVin(resultSet.getInt("vin"));
                car.setBrand(resultSet.getString("brand"));
                car.setModel(resultSet.getString("model"));
                car.setColor(resultSet.getString("color"));
                car.setSteelPrice(resultSet.getFloat("steelPrice"));
                car.setRegistryPrice(resultSet.getInt("registryFee"));
                car.setCo2Emission(resultSet.getInt("co2Emission"));
                car.setAvailable(resultSet.getBoolean("available"));
                car.setDamaged(resultSet.getBoolean("damaged"));

                return car;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }
    // This is a midlertidig metode. Delete it when the real one is added

    // Update
    public void updateCar(int vin, String brand, String model, String color, float steelPrice, float registryPrice,
                          float co2Emission, boolean available, boolean damaged) {
        String selectSql = "SELECT vin FROM car WHERE vin = ? FOR UPDATE";
        String updateSql = "UPDATE car SET brand = ?, model = ?, color = ?, steelPrice = ?, registryFee = ?, co2Emission = ?, available = ?, damaged = ? WHERE vin = ?";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement selectStatement = con.prepareStatement(selectSql)) {
                    selectStatement.setInt(1, vin);
                    try (ResultSet resultSet = selectStatement.executeQuery()) {
                        if (!resultSet.next()) {
                            throw new SQLException("Car not found: " + vin);
                        }
                    }
                }

                try (PreparedStatement updateStatement = con.prepareStatement(updateSql)) {
                    updateStatement.setString(1, brand);
                    updateStatement.setString(2, model);
                    updateStatement.setString(3, color);
                    updateStatement.setFloat(4, steelPrice);
                    updateStatement.setFloat(5, registryPrice);
                    updateStatement.setFloat(6, co2Emission);
                    updateStatement.setBoolean(7, available);
                    updateStatement.setBoolean(8, damaged);
                    updateStatement.setInt(9, vin);
                    if (updateStatement.executeUpdate() == 0) {
                        throw new SQLException("Failed to update car: " + vin);
                    }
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
    public void deleteCar(int vin) {
        String sql = "DELETE FROM car WHERE vin = ?";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setInt(1, vin);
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

    public void setActiveStatus(boolean b, int vin) {
        String selectSql = "SELECT vin FROM car WHERE vin = ? FOR UPDATE";
        String updateSql = "UPDATE car SET available = ? WHERE vin = ?";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement selectStatement = con.prepareStatement(selectSql)) {
                    selectStatement.setInt(1, vin);
                    try (ResultSet resultSet = selectStatement.executeQuery()) {
                        if (!resultSet.next()) {
                            throw new SQLException("Car not found: " + vin);
                        }
                    }
                }

                try (PreparedStatement updateStatement = con.prepareStatement(updateSql)) {
                    updateStatement.setBoolean(1, b);
                    updateStatement.setInt(2, vin);
                    if (updateStatement.executeUpdate() == 0) {
                        throw new SQLException("Failed to update car: " + vin);
                    }
                }
                con.commit();
            } catch (Exception e) {
                con.rollback();
                throw new RuntimeException(e);
            } finally {
                con.setAutoCommit(true);
            }
        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //TODO check autocommit
    public void setDamaged(boolean b, int vin) {
        String selectSql = "SELECT vin FROM car WHERE vin = ? FOR UPDATE";
        String updateSql = "UPDATE car SET damaged = ? WHERE vin = ?";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement selectStatement = con.prepareStatement(selectSql)) {
                    selectStatement.setInt(1, vin);
                    try (ResultSet resultSet = selectStatement.executeQuery()) {
                        if (!resultSet.next()) {
                            throw new SQLException("Car not found: " + vin);
                        }
                    }
                }

                try (PreparedStatement updateStatement = con.prepareStatement(updateSql)) {
                    updateStatement.setBoolean(1, b);
                    updateStatement.setInt(2, vin);
                    if (updateStatement.executeUpdate() == 0) {
                        throw new SQLException("Failed to update car damage status: " + vin);
                    }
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
