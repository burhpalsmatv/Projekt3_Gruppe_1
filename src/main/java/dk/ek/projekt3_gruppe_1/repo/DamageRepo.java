package dk.ek.projekt3_gruppe_1.repo;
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
public class DamageRepo {

    @Autowired
    private DataSource dataSource;

    // Create
    public void saveDamage(Damage damage) {
        String sql = "INSERT INTO damage(title, price)"
                + "VALUES(?, ?)";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setString(1, damage.getTitle());
                    statement.setDouble(2, damage.getPrice());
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
    public List<Damage> getDamages() {
        List<Damage> listOfDamages = new ArrayList<>();

        String sql = "SELECT * FROM damage";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Damage damage = new Damage();
                damage.setDamageId(resultSet.getInt("damageId"));
                damage.setTitle(resultSet.getString("title"));
                damage.setPrice(resultSet.getDouble("price"));

                listOfDamages.add(damage);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfDamages;
    }

    public Damage getDamageById(int damageId) {
        String sql = "SELECT * FROM damage WHERE damageId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, damageId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                Damage damage = new Damage();

                damage.setDamageId(resultSet.getInt("damageId"));
                damage.setTitle(resultSet.getString("title"));
                damage.setPrice(resultSet.getDouble("price"));

                return damage;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    // Update
    public void updateDamageType(int damageId, String title, double price) {

        String selectSql = "SELECT damageId FROM damage WHERE damageId = ? FOR UPDATE";
        String updateSql = "UPDATE damage SET title = ?, price = ? WHERE damageId = ?";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement selectStatement = con.prepareStatement(selectSql)) {
                    selectStatement.setInt(1, damageId);
                    try (ResultSet resultSet = selectStatement.executeQuery()) {
                        if (!resultSet.next()) {
                            throw new SQLException("Damage type not found: " + damageId);
                        }
                    }
                }

                try (PreparedStatement updateStatement = con.prepareStatement(updateSql)) {
                    updateStatement.setString(1, title);
                    updateStatement.setDouble(2, price);
                    updateStatement.setInt(3, damageId);
                    if (updateStatement.executeUpdate() == 0) {
                        throw new SQLException("Failed to update damage type: " + damageId);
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
    public void deleteDamage(int damageId) {
        String sql = "DELETE FROM damage WHERE damageId = ?";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement statement = con.prepareStatement(sql)) {
                    statement.setInt(1, damageId);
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
