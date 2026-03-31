package dao;

import db.DatabaseConnection;
import model.Sale;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SaleDAO {

    public void addSale(Sale s) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String sql = "INSERT INTO sale (product_id, quantity, subtotal, discount, total) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, s.getProductId());
            ps.setInt(2, s.getQuantity());
            ps.setDouble(3, s.getSubtotal());
            ps.setDouble(4, s.getDiscount());
            ps.setDouble(5, s.getTotal());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}