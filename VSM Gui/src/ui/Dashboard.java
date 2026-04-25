package ui;

import dao.CustomerDAO;
import model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class Dashboard extends JFrame {

    JTable table;
    DefaultTableModel model;

    JTextField name, phone, vehicle, service;
    int selectedId = -1;

    public Dashboard() {
        setTitle("Vehicle Service Management");
        setSize(700, 500);
        setLayout(null);

        // Table
        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Phone", "Vehicle", "Service"}, 0
        );
        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 650, 200);
        add(sp);

        // Input fields
        name = createField("Name", 240);
        phone = createField("Phone", 270);
        vehicle = createField("Vehicle", 300);
        service = createField("Service", 330);

        // Buttons
        JButton addBtn = new JButton("Add");
        addBtn.setBounds(50, 380, 80, 30);
        add(addBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(150, 380, 100, 30);
        add(updateBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(280, 380, 100, 30);
        add(deleteBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.setBounds(410, 380, 100, 30);
        add(refreshBtn);

        // Load data
        loadTable();

        // ADD
        addBtn.addActionListener(e -> {
            CustomerDAO.addCustomer(new Customer(
                    0,
                    name.getText(),
                    phone.getText(),
                    vehicle.getText(),
                    service.getText()
            ));
            loadTable();
            clear();
        });

        // DELETE
        deleteBtn.addActionListener(e -> {
            if (selectedId != -1) {
                CustomerDAO.deleteCustomer(selectedId);
                loadTable();
                clear();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row first");
            }
        });

        // UPDATE
        updateBtn.addActionListener(e -> {
            if (selectedId != -1) {
                CustomerDAO.updateCustomer(new Customer(
                        selectedId,
                        name.getText(),
                        phone.getText(),
                        vehicle.getText(),
                        service.getText()
                ));
                loadTable();
                clear();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row first");
            }
        });

        // REFRESH
        refreshBtn.addActionListener(e -> loadTable());

        // Table click
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                selectedId = (int) model.getValueAt(row, 0);

                name.setText(model.getValueAt(row, 1).toString());
                phone.setText(model.getValueAt(row, 2).toString());
                vehicle.setText(model.getValueAt(row, 3).toString());
                service.setText(model.getValueAt(row, 4).toString());
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    JTextField createField(String label, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(20, y, 100, 25);
        add(l);

        JTextField tf = new JTextField();
        tf.setBounds(120, y, 200, 25);
        add(tf);

        return tf;
    }

    void loadTable() {
        model.setRowCount(0);

        List<Customer> list = CustomerDAO.getAllCustomers();

        for (Customer c : list) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getName(),
                    c.getPhone(),
                    c.getVehicle(),
                    c.getService()
            });
        }
    }

    void clear() {
        name.setText("");
        phone.setText("");
        vehicle.setText("");
        service.setText("");
        selectedId = -1;
    }
}
