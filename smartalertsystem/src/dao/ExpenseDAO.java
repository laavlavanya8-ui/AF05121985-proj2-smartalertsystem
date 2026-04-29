package dao;

import util.DBConnection;
import java.sql.*;

public class ExpenseDAO {

    public double getTotalExpenses(int userId) {
        double total = 0;

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT SUM(amount) FROM expenses WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }
}