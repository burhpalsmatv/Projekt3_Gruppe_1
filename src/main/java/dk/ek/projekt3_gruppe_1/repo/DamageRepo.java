package dk.ek.projekt3_gruppe_1.repo;

import dk.ek.projekt3_gruppe_1.model.Car;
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
        String sql = "INSERT INTO damage(titel, price)"
                + "VALUES(?, ?)";

        try(Connection con = dataSource.getConnection();
            PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setString(1, damage.getTitel());
            statement.setDouble(2, damage.getPrice());


            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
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
                damage.setTitel(resultSet.getString("titel"));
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
                damage.setTitel(resultSet.getString("titel"));
                damage.setPrice(resultSet.getDouble("price"));

                return damage;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    // Update
    public void updateDamageType(int damageId, String titel, double price) {

        String sql1 = "SELECT titel, price FROM damage WHERE damageId = ? FOR UPDATE";
        String sql2 = "UPDATE damage SET titel = ?, price = ? WHERE damageId = ?";

        try (Connection con = dataSource.getConnection()) {
            try {
                con.setAutoCommit(false);
                PreparedStatement ps1 = con.prepareStatement(sql1);

                ps1.setInt(1, damageId);
                ResultSet rs = ps1.executeQuery();

                if (!rs.next()) {
                    throw new SQLException("Damage type not found " + damageId);
                }

                PreparedStatement ps2 = con.prepareStatement(sql2);
                ps2.setString(1, titel);
                ps2.setDouble(2, price);
                ps2.setInt(3, damageId);
                if (ps2.executeUpdate() == 0) throw new Exception("Failed to update " + damageId);

                con.commit();

            } catch (Exception e) {
                con.rollback();
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete
    public void deleteDamage(int damageId) {
        String sql = "DELETE FROM damage WHERE damageId = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {
            statement.setInt(1, damageId);
            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
