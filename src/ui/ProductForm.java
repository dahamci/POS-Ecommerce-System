package ui;

import dao.ProductDAO;
import model.Product;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProductForm {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Add Product");
        frame.setSize(500, 550);
        frame.setLayout(null);

        JLabel lblName = new JLabel("Name of Product:");
        lblName.setBounds(20, 20, 100, 25);
        frame.add(lblName);

        JTextField txtName = new JTextField();
        txtName.setBounds(120, 20, 120, 25);
        frame.add(txtName);

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setBounds(20, 60, 100, 25);
        frame.add(lblPrice);

        JTextField txtPrice = new JTextField();
        txtPrice.setBounds(120, 60, 120, 25);
        frame.add(txtPrice);

        JLabel lblQty = new JLabel("Quantity:");
        lblQty.setBounds(20, 100, 100, 25);
        frame.add(lblQty);

        JTextField txtQty = new JTextField();
        txtQty.setBounds(120, 100, 120, 25);
        frame.add(txtQty);

        JButton btnAdd = new JButton("Add Product");
        btnAdd.setBounds(80, 150, 120, 30);
        frame.add(btnAdd);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String name = txtName.getText();
                double price = Double.parseDouble(txtPrice.getText());
                int quantity = Integer.parseInt(txtQty.getText());

                Product p = new Product(name, quantity, price);

                ProductDAO dao = new ProductDAO();
                dao.addProduct(p);

                JOptionPane.showMessageDialog(frame, "Product Added!");
            }
        });

        frame.setVisible(true);
    }
}