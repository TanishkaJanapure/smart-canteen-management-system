
package com.canteen.service;

import com.canteen.util.DBConnection;

import java.sql.*;

public class ReportService {

    public void showAllReports() throws SQLException {

        System.out.println("\n========== SMART CANTEEN REPORTS ==========");

        showReport("1. TOTAL SALES",
            """
            SELECT COUNT(*) AS total_orders,
                   COALESCE(SUM(total_amount), 0) AS total_revenue
            FROM orders
            WHERE status != 'CANCELLED'
            """);

        showReport("2. DAILY SALES",
            """
            SELECT DATE(order_date) AS order_day,
                   COUNT(*) AS total_orders,
                   SUM(total_amount) AS daily_revenue
            FROM orders
            WHERE status != 'CANCELLED'
            GROUP BY DATE(order_date)
            ORDER BY order_day DESC
            """);

        showReport("3. TOP SELLING FOOD",
            """
            SELECT f.food_name,
                   SUM(oi.quantity) AS total_sold,
                   SUM(oi.quantity * oi.price) AS revenue
            FROM order_items oi
            JOIN food_items f ON oi.food_id = f.food_id
            JOIN orders o ON oi.order_id = o.order_id
            WHERE o.status != 'CANCELLED'
            GROUP BY f.food_id, f.food_name
            ORDER BY total_sold DESC
            """);

        showReport("4. LOW STOCK",
            """
            SELECT ingredient_name, quantity,
                   reorder_level, unit
            FROM ingredients
            WHERE quantity <= reorder_level
            """);

        showReport("5. PURCHASE REPORT",
            """
            SELECT s.supplier_name,
                   i.ingredient_name,
                   p.quantity,
                   p.total_cost,
                   p.purchase_date
            FROM purchases p
            JOIN suppliers s ON p.supplier_id = s.supplier_id
            JOIN ingredients i ON p.ingredient_id = i.ingredient_id
            ORDER BY p.purchase_date DESC
            """);

        showReport("6. WASTE REPORT",
            """
            SELECT i.ingredient_name,
                   SUM(w.quantity) AS total_wasted,
                   w.reason
            FROM waste_records w
            JOIN ingredients i ON w.ingredient_id = i.ingredient_id
            GROUP BY i.ingredient_name, w.reason
            """);

        System.out.println("\n========== END OF REPORTS ==========");
    }

    private void showReport(String title, String sql)
            throws SQLException {

        System.out.println("\n---------- " + title + " ----------");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData metadata = rs.getMetaData();
            int columns = metadata.getColumnCount();

            for (int i = 1; i <= columns; i++) {
                System.out.printf("%-25s", metadata.getColumnLabel(i));
            }

            System.out.println();

            boolean found = false;

            while (rs.next()) {
                found = true;

                for (int i = 1; i <= columns; i++) {
                    Object value = rs.getObject(i);
                    System.out.printf("%-25s",
                        value == null ? "NULL" : value.toString());
                }

                System.out.println();
            }

            if (!found) {
                System.out.println("No records found.");
            }
        }
    }
}
