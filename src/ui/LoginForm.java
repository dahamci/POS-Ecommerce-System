package ui;

import dao.UserDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Login");
        frame.setSize(350, 260);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Center window
        frame.setLocationRelativeTo(null);

        // Font
        Font font = new Font("Segoe UI", Font.PLAIN, 12);

        // Title
        JLabel title = new JLabel("Sales Management System");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBounds(40, 5, 260, 30);
        frame.add(title);

        // Username
        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(30, 50, 100, 25);
        lblUser.setFont(font);
        frame.add(lblUser);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(130, 50, 150, 25);
        txtUser.setFont(font);
        txtUser.setToolTipText("Enter your username");
        frame.add(txtUser);

        // Password
        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(30, 90, 100, 25);
        lblPass.setFont(font);
        frame.add(lblPass);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(130, 90, 150, 25);
        txtPass.setFont(font);
        txtPass.setToolTipText("Enter your password");
        frame.add(txtPass);

        // 👁 Show/Hide Password
        JCheckBox showPass = new JCheckBox("Show");
        showPass.setBounds(130, 120, 70, 20);
        showPass.setFont(font);
        frame.add(showPass);

        showPass.addActionListener(e -> {
            if (showPass.isSelected()) {
                txtPass.setEchoChar((char) 0); // show password
            } else {
                txtPass.setEchoChar('*'); // hide password
            }
        });

        // Login Button
        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(110, 160, 120, 30);
        btnLogin.setFont(font);
        btnLogin.setBackground(new Color(200, 220, 240));
        frame.add(btnLogin);

        // Login Action
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String username = txtUser.getText().trim();
                String password = new String(txtPass.getPassword()).trim();

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                    return;
                }

                UserDAO dao = new UserDAO();

                if (dao.validateUser(username, password)) {

                    JOptionPane.showMessageDialog(frame, "Login Successful!");

                    frame.dispose(); // close login
                    ProductSystem.main(null); // open main system

                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid Credentials!");
                }
            }
        });

        frame.setVisible(true);
    }
}
