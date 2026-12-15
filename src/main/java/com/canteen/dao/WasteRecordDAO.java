package com.canteen.dao;

import com.canteen.model.WasteRecord;
import com.canteen.util.DBConnection;
import java.sql.*;

public class WasteRecordDAO {

    public boolean addWaste(WasteRecord waste) {
        String insert = """
            INSERT INTO waste_records (ingredient_id, quantity, reason)
            VALUES (?, ?, ?)
            """;

        String update = """
            UPDATE ingredients
            SET quantity = quantity - ?
            WHERE ingredient_id = ? AND quantity >= ?
            """;

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(insert);
                 PreparedStatement ps2 = con.prepareStatement(update)) {

                ps2.setBigDecimal(1, waste.getQuantity());
                ps2.setInt(2, waste.getIngredientId());
                ps2.setBigDecimal(3, waste.getQuantity());

                if (ps2.executeUpdate() == 0) {
                    throw new SQLException("Insufficient stock or ingredient not found");
                }

                ps1.setInt(1, waste.getIngredientId());
                ps1.setBigDecimal(2, waste.getQuantity());
                ps1.setString(3, waste.getReason());
                ps1.executeUpdate();

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Waste recording failed: " + e.getMessage());
            return false;
        }

    }

public boolean addWasteRecord(com.canteen.model.WasteRecord waste) throws Exception {
    String sql = "INSERT INTO waste_records (ingredient_id, quantity, reason) VALUES (?, ?, ?)";

    try (java.sql.Connection con = com.canteen.util.DBConnection.getConnection()) {
        con.setAutoCommit(false);

        try (java.sql.PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, waste.getIngredientId());
            ps.setBigDecimal(2, waste.getQuantity());
            ps.setString(3, waste.getReason());

            if (ps.executeUpdate() == 0) {
                con.rollback();
                return false;
            }

            String updateSql = "UPDATE ingredients SET quantity = quantity - ? WHERE ingredient_id = ? AND quantity >= ?";

            try (java.sql.PreparedStatement update = con.prepareStatement(updateSql)) {
                update.setBigDecimal(1, waste.getQuantity());
                update.setInt(2, waste.getIngredientId());
                update.setBigDecimal(3, waste.getQuantity());

                if (update.executeUpdate() == 0) {
                    con.rollback();
                    throw new Exception("Insufficient ingredient stock.");
                }
            }

            con.commit();
            return true;

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
        }
    }
}

}
