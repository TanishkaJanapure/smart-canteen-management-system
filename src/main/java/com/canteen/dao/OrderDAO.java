
package com.canteen.dao;

import com.canteen.model.Order;
import com.canteen.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class OrderDAO {

    // ================= ADD ORDER =================

    public int addOrder(Order order) {

        String sql = """
            INSERT INTO orders (user_id, total_amount, status)
            VALUES (?, ?, ?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, order.getUserId());
            ps.setBigDecimal(2, order.getTotalAmount());
            ps.setString(3, order.getStatus());

            if (ps.executeUpdate() > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error adding order: " + e.getMessage());
        }

        return -1;
    }

    // ================= GET ALL ORDERS =================

    public List<Order> getAllOrders() {

        List<Order> list = new ArrayList<>();

        String sql = """
            SELECT order_id, user_id, order_date, total_amount, status
            FROM orders
            ORDER BY order_date DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Order o = new Order();

                o.setOrderId(rs.getInt("order_id"));
                o.setUserId(rs.getInt("user_id"));
                o.setOrderDate(
                        rs.getTimestamp("order_date").toLocalDateTime()
                );
                o.setTotalAmount(rs.getBigDecimal("total_amount"));
                o.setStatus(rs.getString("status"));

                list.add(o);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving orders: " + e.getMessage());
        }

        return list;
    }

    // ================= GET ORDERS BY STUDENT =================

    public List<Order> getOrdersByUserId(int userId) {

        List<Order> list = new ArrayList<>();

        String sql = """
            SELECT order_id, user_id, order_date, total_amount, status
            FROM orders
            WHERE user_id = ?
            ORDER BY order_date DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Order o = new Order();

                    o.setOrderId(rs.getInt("order_id"));
                    o.setUserId(rs.getInt("user_id"));
                    o.setOrderDate(
                            rs.getTimestamp("order_date").toLocalDateTime()
                    );
                    o.setTotalAmount(rs.getBigDecimal("total_amount"));
                    o.setStatus(rs.getString("status"));

                    list.add(o);
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error retrieving student order history: " + e.getMessage()
            );
        }

        return list;
    }
    public List<Order> getAllOrdersWithUserDetails() {

    List<Order> list = new ArrayList<>();

    String sql = """
        SELECT o.order_id, o.user_id, u.name,
               o.order_date, o.total_amount, o.status
        FROM orders o
        JOIN users u ON o.user_id = u.user_id
        ORDER BY o.order_date DESC
        """;

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Order order = new Order();

            order.setOrderId(rs.getInt("order_id"));
            order.setUserId(rs.getInt("user_id"));
            order.setUserName(rs.getString("name"));
            order.setOrderDate(
                    rs.getTimestamp("order_date").toLocalDateTime());
            order.setTotalAmount(rs.getBigDecimal("total_amount"));
            order.setStatus(rs.getString("status"));

            list.add(order);
        }

    } catch (SQLException e) {
        System.out.println("Error fetching all orders: " + e.getMessage());
    }

    return list;
}
// ================= UPDATE ORDER STATUS =================

public boolean updateOrderStatus(int orderId, String status) {

    String sql = """
        UPDATE orders
        SET status = ?
        WHERE order_id = ?
        AND status IN ('PLACED', 'PREPARING')
        """;

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, status);
        ps.setInt(2, orderId);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error updating order status: " + e.getMessage());
    }

    return false;
}
}
