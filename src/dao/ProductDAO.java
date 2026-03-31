package dao;

import db.DatabaseConnection;
import model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public void addProduct(Product p) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String sql = "INSERT INTO product (name, price, quantity) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getQuantity());

            ps.executeUpdate();

            System.out.println("Product added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();

        try {
            Connection conn = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM product";
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");

                Product p = new Product(id, name, quantity, price);
                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void deleteProduct(int id) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String sql = "DELETE FROM product WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Product deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateProduct(int id, String name, double price, int quantity) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String sql = "UPDATE product SET name = ?, price = ?, quantity = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, quantity);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();   //
            System.out.println("Rows updated: " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void reduceQuantity(int productId, int qtySold) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String sql = "UPDATE product SET quantity = quantity - ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, qtySold);
            ps.setInt(2, productId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
