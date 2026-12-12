package dk.ek.projekt3_gruppe_1.repo;
import dk.ek.projekt3_gruppe_1.model.*;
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

    // Create
    public void saveInvoice(Invoice invoice) {
        String sql = "INSERT INTO invoice(clientId, vin, loanPeriodStart, loanPeriodEnd, mileage, sum, isPaid)"
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setInt(1, invoice.getClientId());
                    statement.setInt(2, invoice.getVin());
                    statement.setDate(3, Date.valueOf(invoice.getLoanPeriodStart()));
                    statement.setDate(4, Date.valueOf(invoice.getLoanPeriodEnd()));
                    statement.setFloat(5, invoice.getMileage());
                    statement.setFloat(6, invoice.getSum());
                    statement.setBoolean(7, invoice.isPaid());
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
    public List<Invoice> getAllInvoices() {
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

                listOfInvoices.add(invoice);
                }
            } catch (SQLException e) {
                throw new RuntimeException();
            }
        return listOfInvoices;
    }


    public Invoice getInvoiceById(int invoiceId) {
        String sql = "SELECT * FROM invoice WHERE invoiceId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, invoiceId);

            try (ResultSet resultSet = ps.executeQuery()) {
                if (resultSet.next()) {
                    Invoice invoice = new Invoice();

                    invoice.setInvoiceId(resultSet.getInt("invoiceId"));
                    invoice.setClientId(resultSet.getInt("clientId"));
                    invoice.setVin(resultSet.getInt("vin"));
                    invoice.setLoanPeriodStart(resultSet.getDate("loanPeriodStart").toLocalDate());
                    invoice.setLoanPeriodEnd(resultSet.getDate("loanPeriodEnd").toLocalDate());
                    invoice.setMileage(resultSet.getFloat("mileage"));
                    invoice.setSum(resultSet.getFloat("sum"));
                    invoice.setPaid(resultSet.getBoolean("isPaid"));

                    return invoice;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    // Update

    public void updateInvoicePaid (Invoice invoice) {
        String sql = "UPDATE invoice SET isPaid = ? WHERE invoiceId = ?";
        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setBoolean(1, invoice.isPaid());
                    statement.setInt(2, invoice.getInvoiceId());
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
    public void deleteInvoice(int invoiceId) {
        String sql = "DELETE FROM invoice WHERE invoiceId = ?";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setInt(1, invoiceId);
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
}
