package ui;

import dao.ProductDAO;
import model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ProductTable {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Product List");
        frame.setSize(500, 300);

        String[] columnNames = {"ID", "Name", "Price", "Quantity"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        JTable table = new JTable(model);

        ProductDAO dao = new ProductDAO();
        List<Product> products = dao.getAllProducts();

        for (Product p : products) {
            Object[] row = {
                    p.getId(),
                    p.getName(),
                    p.getPrice(),
                    p.getQuantity()
            };
            model.addRow(row);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);

        frame.setVisible(true);
    }
}