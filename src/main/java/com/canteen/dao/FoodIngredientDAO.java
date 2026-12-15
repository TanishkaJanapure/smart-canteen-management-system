package com.canteen.dao;

import com.canteen.model.FoodIngredient;
import com.canteen.util.DBConnection;
import java.sql.*;
import java.util.*;

public class FoodIngredientDAO {

    public List<FoodIngredient> getIngredientsByFoodId(int foodId) {
        List<FoodIngredient> list = new ArrayList<>();

        String sql = """
            SELECT * FROM food_ingredients WHERE food_id = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, foodId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    FoodIngredient fi = new FoodIngredient();
                    fi.setFoodIngredientId(rs.getInt("food_ingredient_id"));
                    fi.setFoodId(rs.getInt("food_id"));
                    fi.setIngredientId(rs.getInt("ingredient_id"));
                    fi.setQuantityRequired(
                        rs.getBigDecimal("quantity_required"));
                    list.add(fi);
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
}
