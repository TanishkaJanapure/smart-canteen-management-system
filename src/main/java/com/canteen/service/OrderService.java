
package com.canteen.service;

import com.canteen.dao.OrderDAO;
import com.canteen.model.Order;
import com.canteen.util.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class OrderService {

    private final OrderDAO orderDAO = new OrderDAO();

    private record FoodDetails(BigDecimal price) {}

    private record IngredientRequirement(
            int ingredientId,
            BigDecimal quantityRequired
    ) {}

    // ================= PLACE ORDER =================

    public int placeOrder(int userId, Map<Integer, Integer> cart)
            throws SQLException {

        if (cart == null || cart.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty.");
        }

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            if (entry.getKey() <= 0 || entry.getValue() == null
                    || entry.getValue() <= 0) {
                throw new IllegalArgumentException(
                        "Invalid food or quantity."
                );
            }
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                Map<Integer, FoodDetails> foods = new HashMap<>();
                BigDecimal total = BigDecimal.ZERO;

                // 1. Check food availability and calculate bill.
                String foodSql = """
                    SELECT price FROM food_items
                    WHERE food_id = ? AND available = TRUE
                    """;

                try (PreparedStatement ps = con.prepareStatement(foodSql)) {

                    for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

                        ps.setInt(1, entry.getKey());

                        try (ResultSet rs = ps.executeQuery()) {

                            if (!rs.next()) {
                                throw new SQLException(
                                        "Food unavailable. Food ID: "
                                                + entry.getKey()
                                );
                            }

                            BigDecimal price = rs.getBigDecimal("price");

                            foods.put(
                                    entry.getKey(),
                                    new FoodDetails(price)
                            );

                            total = total.add(
                                    price.multiply(
                                            BigDecimal.valueOf(entry.getValue())
                                    )
                            );
                        }
                    }
                }

                // 2. Create the main order.
                int orderId;

                String orderSql = """
                    INSERT INTO orders (user_id, total_amount, status)
                    VALUES (?, ?, 'PLACED')
                    """;

                try (PreparedStatement ps = con.prepareStatement(
                        orderSql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, userId);
                    ps.setBigDecimal(2, total);

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Could not create order."
                            );
                        }

                        orderId = rs.getInt(1);
                    }
                }

                // 3. Save order items and deduct ingredients.
                String itemSql = """
                    INSERT INTO order_items
                    (order_id, food_id, quantity, price)
                    VALUES (?, ?, ?, ?)
                    """;

                String recipeSql = """
                    SELECT fi.ingredient_id, fi.quantity_required
                    FROM food_ingredients fi
                    JOIN ingredients i
                    ON fi.ingredient_id = i.ingredient_id
                    WHERE fi.food_id = ?
                    FOR UPDATE
                    """;

                String stockSql = """
                    UPDATE ingredients
                    SET quantity = quantity - ?
                    WHERE ingredient_id = ? AND quantity >= ?
                    """;

                try (PreparedStatement itemPS =
                             con.prepareStatement(itemSql);

                     PreparedStatement recipePS =
                             con.prepareStatement(recipeSql);

                     PreparedStatement stockPS =
                             con.prepareStatement(stockSql)) {

                    for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

                        int foodId = entry.getKey();
                        int quantity = entry.getValue();

                        BigDecimal price = foods.get(foodId).price();

                        // Save ordered food.
                        itemPS.setInt(1, orderId);
                        itemPS.setInt(2, foodId);
                        itemPS.setInt(3, quantity);
                        itemPS.setBigDecimal(4, price);

                        itemPS.executeUpdate();

                        // Get required ingredients.
                        List<IngredientRequirement> requirements =
                                new ArrayList<>();

                        recipePS.setInt(1, foodId);

                        try (ResultSet rs = recipePS.executeQuery()) {

                            while (rs.next()) {

                                requirements.add(
                                        new IngredientRequirement(
                                                rs.getInt("ingredient_id"),
                                                rs.getBigDecimal(
                                                        "quantity_required"
                                                )
                                        )
                                );
                            }
                        }

                        if (requirements.isEmpty()) {
                            throw new SQLException(
                                    "No ingredients configured for food ID: "
                                            + foodId
                            );
                        }

                        // Deduct required ingredient quantities.
                        for (IngredientRequirement requirement : requirements) {

                            BigDecimal required =
                                    requirement.quantityRequired()
                                            .multiply(
                                                    BigDecimal.valueOf(quantity)
                                            );

                            stockPS.setBigDecimal(1, required);
                            stockPS.setInt(2, requirement.ingredientId());
                            stockPS.setBigDecimal(3, required);

                            if (stockPS.executeUpdate() == 0) {
                                throw new SQLException(
                                        "Insufficient stock for ingredient ID: "
                                                + requirement.ingredientId()
                                );
                            }
                        }
                    }
                }

                // 4. Commit everything together.
                con.commit();

                System.out.println("Order placed successfully!");
                System.out.println("Order ID: " + orderId);
                System.out.println("Total Bill: Rs. " + total);

                return orderId;

            } catch (Exception e) {

                con.rollback();
                throw e;
            }
        }
    }
  public boolean updateOrderStatus(int orderId, String status) {

    if (!status.equals("PREPARING") &&
        !status.equals("COMPLETED")) {
        System.out.println("Invalid order status.");
        return false;
    }

    return orderDAO.updateOrderStatus(orderId, status);
}
    // ================= GET ALL ORDERS =================

    public List<Order> getAllOrders() {
        return orderDAO.getAllOrders();
    }

    // ================= STUDENT ORDER HISTORY =================

    public List<Order> getOrdersByUserId(int userId) {
        return orderDAO.getOrdersByUserId(userId);
    }
    public List<Order> getAllOrdersWithUserDetails() {
    return orderDAO.getAllOrdersWithUserDetails();
}
}
