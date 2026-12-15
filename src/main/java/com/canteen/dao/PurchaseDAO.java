
package com.canteen.dao;

import com.canteen.model.Purchase;
import com.canteen.util.DBConnection;
import java.sql.*;

public class PurchaseDAO {

    public boolean addPurchase(Purchase p) {
        String insert = """
            INSERT INTO purchases
            (supplier_id, ingredient_id, quantity, total_cost)
            VALUES (?, ?, ?, ?)
            """;

        String update = """
            UPDATE ingredients
            SET quantity = quantity + ?
            WHERE ingredient_id = ?
            """;

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(insert);
                 PreparedStatement ps2 = con.prepareStatement(update)) {

                ps1.setInt(1, p.getSupplierId());
                ps1.setInt(2, p.getIngredientId());
                ps1.setBigDecimal(3, p.getQuantity());
                ps1.setBigDecimal(4, p.getTotalCost());
                ps1.executeUpdate();

                ps2.setBigDecimal(1, p.getQuantity());
                ps2.setInt(2, p.getIngredientId());

                if (ps2.executeUpdate() == 0) {
                    throw new SQLException("Ingredient not found");
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Purchase failed: " + e.getMessage());
            return false;
        }
    }
}
