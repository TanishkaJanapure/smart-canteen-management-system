
package com.canteen.dao;

import com.canteen.model.Ingredient;
import com.canteen.util.DBConnection;

import java.sql.*;
import java.util.*;

public class IngredientDAO {

    public boolean addIngredient(Ingredient i) {
        String sql = """
            INSERT INTO ingredients
            (ingredient_name, quantity, unit, reorder_level)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, i.getIngredientName());
            ps.setBigDecimal(2, i.getQuantity());
            ps.setString(3, i.getUnit());
            ps.setBigDecimal(4, i.getReorderLevel());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public List<Ingredient> getAllIngredients() {
        List<Ingredient> list = new ArrayList<>();
        String sql = "SELECT * FROM ingredients";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ingredient i = new Ingredient();
                i.setIngredientId(rs.getInt("ingredient_id"));
                i.setIngredientName(rs.getString("ingredient_name"));
                i.setQuantity(rs.getBigDecimal("quantity"));
                i.setUnit(rs.getString("unit"));
                i.setReorderLevel(rs.getBigDecimal("reorder_level"));
                list.add(i);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public boolean updateStock(int id, java.math.BigDecimal quantity) {
        String sql = """
            UPDATE ingredients
            SET quantity = ?
            WHERE ingredient_id = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, quantity);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public List<Ingredient> getLowStockIngredients() {
        List<Ingredient> list = new ArrayList<>();

        String sql = """
            SELECT * FROM ingredients
            WHERE quantity <= reorder_level
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ingredient i = new Ingredient();
                i.setIngredientId(rs.getInt("ingredient_id"));
                i.setIngredientName(rs.getString("ingredient_name"));
                i.setQuantity(rs.getBigDecimal("quantity"));
                i.setUnit(rs.getString("unit"));
                i.setReorderLevel(rs.getBigDecimal("reorder_level"));
                list.add(i);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
}
