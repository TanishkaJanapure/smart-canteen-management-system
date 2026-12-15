package com.canteen.dao;

import com.canteen.model.FoodItem;
import com.canteen.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FoodItemDAO {

    // Add food item
    public boolean addFoodItem(FoodItem food) {

        String sql = """
                INSERT INTO food_items
                (food_name, category, price, available, description)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, food.getFoodName());
            ps.setString(2, food.getCategory());
            ps.setBigDecimal(3, food.getPrice());
            ps.setBoolean(4, food.isAvailable());
            ps.setString(5, food.getDescription());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error adding food: " + e.getMessage());
            return false;
        }
    }

    // Display all food items
    public List<FoodItem> getAllFoodItems() {

        List<FoodItem> foodList = new ArrayList<>();

        String sql = "SELECT * FROM food_items";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                FoodItem food = new FoodItem();

                food.setFoodId(rs.getInt("food_id"));
                food.setFoodName(rs.getString("food_name"));
                food.setCategory(rs.getString("category"));
                food.setPrice(rs.getBigDecimal("price"));
                food.setAvailable(rs.getBoolean("available"));
                food.setDescription(rs.getString("description"));

                foodList.add(food);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving food: " + e.getMessage());
        }

        return foodList;
    }

    // Update food price
    
public boolean updatePrice(int foodId, java.math.BigDecimal price) throws Exception {
    String sql = "UPDATE food_items SET price = ? WHERE food_id = ?";

    try (java.sql.Connection con = com.canteen.util.DBConnection.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setBigDecimal(1, price);
        ps.setInt(2, foodId);

        return ps.executeUpdate() > 0;
    }
}

    // Delete food item
    public boolean deleteFoodItem(int foodId) {

        String sql = "DELETE FROM food_items WHERE food_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, foodId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting food: " + e.getMessage());
            return false;
        }
    }
}
