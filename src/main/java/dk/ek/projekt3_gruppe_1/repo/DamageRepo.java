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

    public List<Damage> getAllDamages() {
        List<Damage> listOfDamages = new ArrayList<>();

        String sql = "SELECT * FROM damage";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Damage damage = new Damage();
                damage.setDamageId(resultSet.getInt("damageId"));
                damage.setTitle(resultSet.getString("titel"));
                damage.setPrice(resultSet.getDouble("price"));

                listOfDamages.add(damage);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return listOfDamages;
    }
}
