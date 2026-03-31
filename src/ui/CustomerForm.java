package ui;

import dao.CustomerDAO;
import model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class CustomerForm {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Customer System");
        frame.setSize(400, 350);
        frame.setLayout(null);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(20, 20, 80, 25);
        frame.add(lblName);

        JTextField txtName = new JTextField();
        txtName.setBounds(100, 20, 120, 25);
        frame.add(txtName);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(20, 60, 80, 25);
        frame.add(lblPhone);

        JTextField txtPhone = new JTextField();
        txtPhone.setBounds(100, 60, 120, 25);
        frame.add(txtPhone);

        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(240, 40, 100, 30);
        frame.add(btnAdd);

        String[] columns = {"ID", "Name", "Phone"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 120, 340, 150);
        frame.add(sp);

        CustomerDAO dao = new CustomerDAO();

        loadTable(model, dao);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String name = txtName.getText();
                String phone = txtPhone.getText();

                if (name.isEmpty() || phone.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Fill all fields!");
                    return;
                }

                dao.addCustomer(new Customer(name, phone));

                model.setRowCount(0);
                loadTable(model, dao);

                txtName.setText("");
                txtPhone.setText("");
            }
        });

        frame.setVisible(true);
    }

    public static void loadTable(DefaultTableModel model, CustomerDAO dao) {
        List<Customer> list = dao.getAllCustomers();

        for (Customer c : list) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getName(),
                    c.getPhone()
            });
        }
    }
}
