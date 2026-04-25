package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class LoginFrame extends JFrame {

    JTextField userField;
    JPasswordField passField;

    public LoginFrame() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(null);

        JLabel u = new JLabel("Username:");
        u.setBounds(30, 30, 80, 25);
        add(u);

        userField = new JTextField();
        userField.setBounds(120, 30, 120, 25);
        add(userField);

        JLabel p = new JLabel("Password:");
        p.setBounds(30, 70, 80, 25);
        add(p);

        passField = new JPasswordField();
        passField.setBounds(120, 70, 120, 25);
        add(passField);

        JButton login = new JButton("Login");
        login.setBounds(90, 110, 100, 30);
        add(login);

        login.addActionListener(e -> loginUser());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void loginUser() {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, userField.getText());
            ps.setString(2, new String(passField.getPassword()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Success");
                new Dashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
