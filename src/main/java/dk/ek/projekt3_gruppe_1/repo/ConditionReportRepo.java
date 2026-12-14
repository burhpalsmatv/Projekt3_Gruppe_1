package dk.ek.projekt3_gruppe_1.repo;
import dk.ek.projekt3_gruppe_1.model.ConditionReport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ConditionReportRepo {

    @Autowired
    private DataSource dataSource;

    // Create
    public int saveConditionReport(ConditionReport conditionReport) {
        String sql = "INSERT INTO conditionRep(clientId, userId, vin, priceOfDamages, fdm, creationDate, inspectionDate, completionDate)"
                + " VALUES(?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                int conditionReportId;
                try (PreparedStatement statement = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                    statement.setInt(1, conditionReport.getClientId());
                    statement.setInt(2, conditionReport.getUserId());
                    statement.setInt(3, conditionReport.getVin());
                    statement.setFloat(4, conditionReport.getPriceOfDamages());
                    statement.setBoolean(5, conditionReport.getIsFDM());
                    statement.setTimestamp(6, Timestamp.valueOf(conditionReport.getCreationDate()));
                    statement.setDate(7, Date.valueOf(conditionReport.getInspectionDate()));

                    if (conditionReport.getCompletionDate() != null) {
                        statement.setDate(8, Date.valueOf(conditionReport.getCompletionDate()));
                    } else {
                        statement.setNull(8, Types.DATE);
                    }
                    statement.executeUpdate();

                    try (ResultSet keys = statement.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Could not retrieve the created condition report ID.");
                        }
                        conditionReportId = keys.getInt(1);
                    }
                }
                con.commit();
                return conditionReportId;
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
                conditionReport.setVin(resultSet.getInt("vin"));
                conditionReport.setPriceOfDamages(resultSet.getFloat("priceOfDamages"));
                conditionReport.setFDM(resultSet.getBoolean("FDM"));
                conditionReport.setCreationDate(resultSet.getTimestamp("creationDate").toLocalDateTime());
                conditionReport.setInspectionDate(resultSet.getDate("inspectionDate").toLocalDate());

                // Tjek om completionDate er null, for ellers failer "toLocalDate()"
                Date completionDate = resultSet.getDate("completionDate");
                if (completionDate != null) {
                    conditionReport.setCompletionDate(resultSet.getDate("completionDate").toLocalDate());
                }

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
                    conditionReport.setVin(resultSet.getInt("vin"));
                    conditionReport.setPriceOfDamages(resultSet.getFloat("priceOfDamages"));
                    conditionReport.setFDM(resultSet.getBoolean("FDM"));
                    conditionReport.setCreationDate(resultSet.getTimestamp("creationDate").toLocalDateTime());
                    conditionReport.setInspectionDate(resultSet.getDate("inspectionDate").toLocalDate());

                    // Tjek om completionDate er null, for ellers failer "toLocalDate()"
                    Date completionDate = resultSet.getDate("completionDate");
                    if (completionDate != null) {
                        conditionReport.setCompletionDate(resultSet.getDate("completionDate").toLocalDate());
                    }

                    return conditionReport;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    // Update
    public void updateCompletionDate(int conditionReportId, LocalDate completionDate) {
        String sql = "UPDATE conditionRep SET completionDate = ? WHERE conditionRepId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(completionDate));
            ps.setInt(2, conditionReportId);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateConditionReport(ConditionReport conditionReport) {
        String sql = "UPDATE conditionRep SET inspectionDate = ?, completionDate = ? " +
                "WHERE conditionRepId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(conditionReport.getInspectionDate()));

            if (conditionReport.getCompletionDate() != null) {
                ps.setDate(2, Date.valueOf(conditionReport.getCompletionDate()));
            } else {
                ps.setNull(2, Types.DATE);
            }

            ps.setInt(3, conditionReport.getConditionReportId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Delete
}
