package ui;

import dao.ProductDAO;
import dao.CustomerDAO;
import dao.SaleDAO;
import model.Product;
import model.Customer;
import model.Sale;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.util.List;

public class ProductSystem {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Sales System");
        frame.setSize(650, 550);

        JTabbedPane tabbedPane = new JTabbedPane();

        // ================= PRODUCT PANEL =================
        JPanel productPanel = new JPanel();
        productPanel.setLayout(null);

        JLabel lblName = new JLabel("Product Name:");
        lblName.setBounds(20, 20, 120, 25);
        productPanel.add(lblName);

        JTextField txtName = new JTextField();
        txtName.setBounds(140, 20, 120, 25);
        productPanel.add(txtName);

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setBounds(20, 60, 80, 25);
        productPanel.add(lblPrice);

        JTextField txtPrice = new JTextField();
        txtPrice.setBounds(140, 60, 120, 25);
        productPanel.add(txtPrice);

        JLabel lblQty = new JLabel("Quantity:");
        lblQty.setBounds(20, 100, 80, 25);
        productPanel.add(lblQty);

        JTextField txtQty = new JTextField();
        txtQty.setBounds(140, 100, 120, 25);
        productPanel.add(txtQty);

        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(280, 20, 100, 30);
        productPanel.add(btnAdd);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(280, 60, 100, 30);
        productPanel.add(btnDelete);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(280, 100, 100, 30);
        productPanel.add(btnUpdate);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(500, 50, 100, 30);
        frame.add(btnLogout);



        btnAdd.setBackground(new Color(200, 230, 200));     // light green
        btnDelete.setBackground(new Color(240, 200, 200));  // light red
        btnUpdate.setBackground(new Color(200, 220, 240));  // light blue

        String[] pcolumns = {"ID", "Name", "Price", "Quantity"};
        DefaultTableModel pmodel = new DefaultTableModel(pcolumns, 0);
        JTable ptable = new JTable(pmodel);

        JScrollPane pscroll = new JScrollPane(ptable);
        pscroll.setBounds(20, 150, 580, 180);
        productPanel.add(pscroll);

        productPanel.setBorder(BorderFactory.createTitledBorder("Products"));


        ProductDAO pdao = new ProductDAO();
        final int[] selectedId = { -1 };

        loadProductTable(pmodel, pdao);

        btnAdd.addActionListener(e -> {
            try {
                String name = txtName.getText();
                double price = Double.parseDouble(txtPrice.getText());
                int qty = Integer.parseInt(txtQty.getText());

                pdao.addProduct(new Product(name, qty, price));
                refreshProductTable(pmodel, pdao);

                // CLEAR FIELDS
                txtName.setText("");
                txtPrice.setText("");
                txtQty.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        btnDelete.addActionListener(e -> {
            if (selectedId[0] == -1) {
                JOptionPane.showMessageDialog(frame, "Select a row!");
                return;
            }
            pdao.deleteProduct(selectedId[0]);
            refreshProductTable(pmodel, pdao);
        });

        btnUpdate.addActionListener(e -> {
            try {
                if (selectedId[0] == -1) {
                    JOptionPane.showMessageDialog(frame, "Select a row!");
                    return;
                }

                String name = txtName.getText();
                double price = Double.parseDouble(txtPrice.getText());
                int qty = Integer.parseInt(txtQty.getText());

                pdao.updateProduct(selectedId[0], name, price, qty);
                refreshProductTable(pmodel, pdao);

                // 🔥 CLEAR FIELDS
                txtName.setText("");
                txtPrice.setText("");
                txtQty.setText("");
                selectedId[0] = -1;

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        btnLogout.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(frame,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                frame.dispose(); // close main system
                LoginForm.main(null); // go back to login
            }
        });

        ptable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = ptable.getSelectedRow();
                selectedId[0] = (int) pmodel.getValueAt(row, 0);

                txtName.setText(pmodel.getValueAt(row, 1).toString());
                txtPrice.setText(pmodel.getValueAt(row, 2).toString());
                txtQty.setText(pmodel.getValueAt(row, 3).toString());
            }
        });

        // ================= CUSTOMER PANEL =================
        JPanel customerPanel = new JPanel();
        customerPanel.setLayout(null);

        JLabel lblCName = new JLabel("Name:");
        lblCName.setBounds(20, 20, 80, 25);
        customerPanel.add(lblCName);

        JTextField txtCName = new JTextField();
        txtCName.setBounds(100, 20, 120, 25);
        customerPanel.add(txtCName);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(20, 60, 80, 25);
        customerPanel.add(lblPhone);

        JTextField txtPhone = new JTextField();
        txtPhone.setBounds(100, 60, 120, 25);
        customerPanel.add(txtPhone);

        JButton btnCAdd = new JButton("Add");
        btnCAdd.setBounds(240, 40, 100, 30);
        customerPanel.add(btnCAdd);

        String[] ccolumns = {"ID", "Name", "Phone"};
        DefaultTableModel cmodel = new DefaultTableModel(ccolumns, 0);
        JTable ctable = new JTable(cmodel);

        JScrollPane cscroll = new JScrollPane(ctable);
        cscroll.setBounds(20, 120, 580, 180);
        customerPanel.add(cscroll);

        customerPanel.setBorder(BorderFactory.createTitledBorder("Customers"));


        CustomerDAO cdao = new CustomerDAO();
        loadCustomerTable(cmodel, cdao);

        btnCAdd.addActionListener(e -> {
            String name = txtCName.getText();
            String phone = txtPhone.getText();

            if (name.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Fill all fields!");
                return;
            }

            cdao.addCustomer(new Customer(name, phone));
            refreshCustomerTable(cmodel, cdao);

            txtCName.setText("");
            txtPhone.setText("");
        });

        // ================= SALES PANEL =================
        JPanel salesPanel = new JPanel();
        salesPanel.setLayout(null);

        JButton btnDownload = new JButton("Download Invoice");
        btnDownload.setBounds(120, 230, 180, 30);
        salesPanel.add(btnDownload);

// CUSTOMER DROPDOWN
        JLabel lblCustomer = new JLabel("Customer:");
        lblCustomer.setBounds(20, 20, 100, 25);
        salesPanel.add(lblCustomer);

        JComboBox<String> cmbCustomer = new JComboBox<>();
        cmbCustomer.setBounds(120, 20, 180, 25);
        salesPanel.add(cmbCustomer);

// PRODUCT DROPDOWN
        JLabel lblProduct = new JLabel("Product:");
        lblProduct.setBounds(20, 60, 100, 25);
        salesPanel.add(lblProduct);

        JComboBox<String> cmbProduct = new JComboBox<>();
        cmbProduct.setBounds(120, 60, 180, 25);
        salesPanel.add(cmbProduct);

// QUANTITY
        JLabel lblSQty = new JLabel("Quantity:");
        lblSQty.setBounds(20, 100, 100, 25);
        salesPanel.add(lblSQty);

        JTextField txtSQty = new JTextField();
        txtSQty.setBounds(120, 100, 100, 25);
        salesPanel.add(txtSQty);
// DISCOUNT
        JLabel lblDiscount = new JLabel("Discount %:");
        lblDiscount.setBounds(20, 140, 100, 25);
        salesPanel.add(lblDiscount);

        JTextField txtDiscount = new JTextField("0");
        txtDiscount.setBounds(120, 140, 100, 25);
        salesPanel.add(txtDiscount);

// BUTTON
        JButton btnSale = new JButton("Generate Invoice");
        btnSale.setBounds(120, 180, 180, 30);
        salesPanel.add(btnSale);


        salesPanel.setBorder(BorderFactory.createTitledBorder("Sales"));



// DAO
        CustomerDAO cdao2 = new CustomerDAO();
        ProductDAO pdao2 = new ProductDAO();
        loadCustomers(cmbCustomer, cdao2);
        loadProducts(cmbProduct, pdao2);
        SaleDAO sdao = new SaleDAO();

// LOAD CUSTOMERS
        List<Customer> customers = cdao2.getAllCustomers();
        for (Customer c : customers) {
            cmbCustomer.addItem(c.getId() + " - " + c.getName());
        }

// LOAD PRODUCTS
        List<Product> products = pdao2.getAllProducts();
        for (Product p : products) {
            cmbProduct.addItem(p.getId() + " - " + p.getName());
        }

        final double[] subtotalHolder = {0};
        final double[] discountHolder = {0};
        final double[] totalHolder = {0};
        final int[] productHolder = {0};
        final int[] qtyHolder = {0};

// BUTTON LOGIC
        btnSale.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try {
                    if (cmbProduct.getSelectedItem() == null) {
                        JOptionPane.showMessageDialog(frame, "Select a product!");
                        return;
                    }

                    String selectedProduct = cmbProduct.getSelectedItem().toString();
                    int productId = Integer.parseInt(selectedProduct.split(" - ")[0]);

                    int qty = Integer.parseInt(txtSQty.getText().trim());
                    double discount = 0;
                    String dText = txtDiscount.getText().trim();

                    if (!dText.isEmpty()) {
                        discount = Double.parseDouble(dText);
                    }

                    List<Product> list = pdao2.getAllProducts();
                    double price = 0;

                    for (Product p : list) {
                        if (p.getId() == productId) {
                            price = p.getPrice();
                            break;
                        }
                    }

                    int availableQty = 0;

                    for (Product p : list) {
                        if (p.getId() == productId) {
                            price = p.getPrice();
                            availableQty = p.getQuantity();
                            break;
                        }
                    }

                    if (qty > availableQty) {
                        JOptionPane.showMessageDialog(frame, "Not enough stock!");
                        return;
                    }

                    double subtotal = price * qty;
                    double discountAmount = subtotal * (discount / 100);
                    double total = subtotal - discountAmount;

                    subtotalHolder[0] = subtotal;
                    discountHolder[0] = discountAmount;
                    totalHolder[0] = total;
                    productHolder[0] = productId;
                    qtyHolder[0] = qty;

                    // SAVE SALE
                    sdao.addSale(new Sale(productId, qty, subtotal, discountAmount, total));
                    pdao2.reduceQuantity(productId, qty);
                    refreshProductTable(pmodel, pdao2);   // refresh product table

                    selectedId[0] = -1;                  // clear selected row

                    tabbedPane.setSelectedIndex(0);      // go back to Products tab

                    // INVOICE
                    JOptionPane.showMessageDialog(frame,
                            "----- INVOICE -----\n" +
                                    "Product ID: " + productId +
                                    "\nQuantity: " + qty +
                                    "\nSubtotal: " + subtotal +
                                    "\nDiscount: " + discountAmount +
                                    "\nTotal: " + total
                    );

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input!");
                }

            }
        });

        btnDownload.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (totalHolder[0] == 0) {
                    JOptionPane.showMessageDialog(frame, "Generate invoice first!");
                    return;
                }

                try (FileWriter writer = new FileWriter("invoice.txt", true)) {

                    writer.write("----- INVOICE -----\n");
                    writer.write("Product ID: " + productHolder[0] + "\n");
                    writer.write("Quantity: " + qtyHolder[0] + "\n");
                    writer.write("Subtotal: " + subtotalHolder[0] + "\n");
                    writer.write("Discount: " + discountHolder[0] + "\n");
                    writer.write("Total: " + totalHolder[0] + "\n");

                    writer.write("\n------------------------\n\n");
                    JOptionPane.showMessageDialog(frame, "Invoice saved!");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Error saving file!");
                }
            }
        });



        // ================= TABS =================
        tabbedPane.add("Products", productPanel);
        tabbedPane.add("Customers", customerPanel);
        tabbedPane.add("Sales", salesPanel);

        frame.add(tabbedPane);
        tabbedPane.addChangeListener(e -> {
            if (tabbedPane.getSelectedIndex() == 2) { // Sales tab
                loadCustomers(cmbCustomer, cdao2);
                loadProducts(cmbProduct, pdao2);
            }
        });

        frame.setVisible(true);
    }

    public static void loadProductTable(DefaultTableModel model, ProductDAO dao) {
        List<Product> list = dao.getAllProducts();
        for (Product p : list) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getPrice(), p.getQuantity()});
        }
    }

    public static void refreshProductTable(DefaultTableModel model, ProductDAO dao) {
        model.setRowCount(0);
        loadProductTable(model, dao);
    }

    // ===== LOAD CUSTOMERS DROPDOWN =====
    public static void loadCustomers(JComboBox<String> cmbCustomer, CustomerDAO dao) {
        cmbCustomer.removeAllItems();

        List<Customer> list = dao.getAllCustomers();
        for (Customer c : list) {
            cmbCustomer.addItem(c.getId() + " - " + c.getName());
        }
    }

    // ===== LOAD PRODUCTS DROPDOWN =====
    public static void loadProducts(JComboBox<String> cmbProduct, ProductDAO dao) {
        cmbProduct.removeAllItems();

        List<Product> list = dao.getAllProducts();
        for (Product p : list) {
            cmbProduct.addItem(p.getId() + " - " + p.getName());
        }
    }

    public static void loadCustomerTable(DefaultTableModel model, CustomerDAO dao) {
        CustomerForm.loadTable(model, dao);
    }

    public static void refreshCustomerTable(DefaultTableModel model, CustomerDAO dao) {
        model.setRowCount(0);
        loadCustomerTable(model, dao);
    }

    // Logout panel


}