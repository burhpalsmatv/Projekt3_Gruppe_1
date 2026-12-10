package dk.ek.projekt3_gruppe_1.repo;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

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
        String sql = "INSERT INTO car(vehicleNo, vin, brand, model, color, steelPrice, registryFee, co2Emission, available, damaged)" + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setInt(1, car.getVehicleNo());
            statement.setInt(2, car.getVin());
            statement.setString(3, car.getBrand());
            statement.setString(4, car.getModel());
            statement.setString(5, car.getColor());
            statement.setFloat(6, car.getSteelPrice());
            statement.setFloat(7, car.getRegistryPrice());
            statement.setFloat(8, car.getCo2Emission());
            statement.setBoolean(9, car.isAvailable());
            statement.setBoolean(10, car.isDamaged());

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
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
            // Man kan kun vælge mellem 3 muligheder lige nu, og det er i en dropdown (Se skadeogudbedring.html og CarController ("/skadeogudbedring") ) )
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
                car.setVehicleNo(resultSet.getInt("VehicleNo"));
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

        String sql = "SELECT car.vehicleNo, car.vin, brand, model, color, steelPrice, registryFee, co2Emission, available, invoice.loanPeriodStart, invoice.loanPeriodEnd FROM car INNER JOIN invoice ON invoice.vehicleNo = car.vehicleNo AND invoice.vin = car.vin" + sorterResult;

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Car car = new Car();
                car.setVehicleNo(resultSet.getInt("vehicleNo"));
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
    public Car getCarByID(int vehicleNo) {

        String sql = "SELECT * FROM car WHERE vehicleNo = ?";

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, vehicleNo);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                Car car = new Car();

                car.setVehicleNo(resultSet.getInt("vehicleNo"));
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
    public void updateCar(Car updatedCar) {
        String sql = "UPDATE car SET vin = ?, brand = ?, model = ?, color = ?, steelPrice = ?, registryFee = ?, co2Emission = ?, available = ?, damaged = ? WHERE vehicleNo = ?";

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setInt(1, updatedCar.getVin());
            statement.setString(2, updatedCar.getBrand());
            statement.setString(3, updatedCar.getModel());
            statement.setString(4, updatedCar.getColor());
            statement.setFloat(5, updatedCar.getSteelPrice());
            statement.setFloat(6, updatedCar.getRegistryPrice());
            statement.setFloat(7, updatedCar.getCo2Emission());
            statement.setBoolean(8, updatedCar.isAvailable());
            statement.setInt(9, updatedCar.getVehicleNo());
            statement.setBoolean(10, updatedCar.isDamaged());
            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // Delete
    public void deleteCar(int vehicleNo) {
        String sql = "DELETE FROM car WHERE vehicleNo = ?";

        try (Connection con = dataSource.getConnection(); PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setInt(1, vehicleNo);
            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    //TODO check autocommit
    public void setDamaged(boolean b, int vehicleNo) {
        String sql1 = "SELECT damaged FROM car WHERE vehicleNo = ? FOR UPDATE";
        String sql2 = "UPDATE car SET damaged = ? WHERE vehicleNo = ?";

        try (Connection con = dataSource.getConnection()) {
            try {
                con.setAutoCommit(false);
                PreparedStatement ps1 = con.prepareStatement(sql1);

                ps1.setInt(1, vehicleNo);
                ResultSet rs = ps1.executeQuery();

                if (!rs.next()) {
                    throw new SQLException("Car not found " + vehicleNo);
                }

                PreparedStatement ps2 = con.prepareStatement(sql2);
                ps2.setBoolean(1, b);
                ps2.setInt(2, vehicleNo);

                if (ps2.executeUpdate() == 0) throw new Exception("Failed to update " + vehicleNo);

                con.commit();
                con.setAutoCommit(true);

            } catch (Exception e) {
                con.rollback();
                con.setAutoCommit(true);
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
