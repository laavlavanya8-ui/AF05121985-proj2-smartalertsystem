
package dao;

import util.DBConnection;
import java.sql.*;

public class BudgetDAO {

    public double getBudget(int userId) {
        double budget = 0;

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT monthly_limit FROM budget WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                budget = rs.getDouble("monthly_limit");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return budget;
    }
}