package dk.ek.projekt3_gruppe_1.repo;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class InvoiceRepo {
    @Autowired
    private DataSource dataSource;

    public List<Invoice> getAllInvoice() {
        List<Invoice> listOfInvoices = new ArrayList<>();
        String sql = "SELECT * FROM INVOICE";

            try (Connection con = dataSource.getConnection();
                 PreparedStatement statement = con.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while(resultSet.next()) {
                Invoice invoice = new Invoice();
                invoice.setInvoiceId(resultSet.getInt("invoiceId"));
                invoice.setClientId(resultSet.getInt("clientId"));
                invoice.setVin(resultSet.getInt("vin"));
                invoice.setLoanPeriodStart(resultSet.getDate("loanPeriodStart").toLocalDate());
                invoice.setLoanPeriodEnd(resultSet.getDate("loanPeriodEnd").toLocalDate());
                invoice.setMileage(resultSet.getFloat("mileage"));
                invoice.setSum(resultSet.getFloat("sum"));
                invoice.setPaid(resultSet.getBoolean("isPaid"));
                }
            } catch (SQLException e) {
                throw new RuntimeException();
            }
        return listOfInvoices;
    }


    public void deleteInvoice(int invoiceId) {
        String sql = "DELETE FROM invoice WHERE invoiceId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setInt(1, invoiceId);
            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }


    public void saveInvoice(Invoice invoice) {
        String sql = "INSERT INTO invoice(clientId, vehicleNo, vin, loanPeriodStart, loanPeriodEnd, mileage, sum, isPaid)"
                + "VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        try(Connection con = dataSource.getConnection();
            PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, invoice.getClientId());
            statement.setInt(2, invoice.getVehicleNo());
            statement.setInt(3, invoice.getVin());
            statement.setDate(4, Date.valueOf(invoice.getLoanPeriodStart()));
            statement.setDate(5, Date.valueOf(invoice.getLoanPeriodEnd()));
            statement.setFloat(6, invoice.getMileage());
            statement.setFloat(7, invoice.getSum());
            statement.setBoolean(8, invoice.isPaid());

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void updateCar(Car updatedCar) {
        String sql = "UPDATE car SET vin = ?, brand = ?, model = ?, color = ?, steelPrice = ?, registryFee = ?, co2Emission = ?, available = ? WHERE vehicleNo = ?";

        try(Connection con = dataSource.getConnection();
            PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setInt(1, updatedCar.getVehicleNo());
            statement.setInt(2, updatedCar.getVin());
            statement.setString(3, updatedCar.getBrand());
            statement.setString(4, updatedCar.getModel());
            statement.setString(5, updatedCar.getColor());
            statement.setFloat(6, updatedCar.getSteelPrice());
            statement.setFloat(7, updatedCar.getRegistryPrice());
            statement.setFloat(8, updatedCar.getCo2Emission());
            statement.setBoolean(9, updatedCar.isAvailable());
            statement.executeUpdate();

        } catch(SQLException e) {
            e.printStackTrace();
        }

    }
}
