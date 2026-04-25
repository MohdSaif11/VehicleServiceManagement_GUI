package ui;

import dao.CustomerDAO;
import model.Customer;

import javax.swing.*;

public class AddCustomerForm extends JFrame {

    JTextField name, phone, vehicle, service;

    public AddCustomerForm() {
        setTitle("Add Customer");
        setSize(400, 300);
        setLayout(null);

        name = createField("Name", 30);
        phone = createField("Phone", 70);
        vehicle = createField("Vehicle", 110);
        service = createField("Service", 150);

        JButton save = new JButton("Save");
        save.setBounds(120, 200, 120, 30);
        add(save);

        save.addActionListener(e -> saveCustomer());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private JTextField createField(String label, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(30, y, 100, 25);
        add(l);

        JTextField tf = new JTextField();
        tf.setBounds(150, y, 180, 25);
        add(tf);

        return tf;
    }

    private void saveCustomer() {
        Customer c = new Customer(
                0,
                name.getText(),
                phone.getText(),
                vehicle.getText(),
                service.getText()
        );

        CustomerDAO.addCustomer(c);

        JOptionPane.showMessageDialog(this, "Saved Successfully");

        // clear fields
        name.setText("");
        phone.setText("");
        vehicle.setText("");
        service.setText("");

        name.requestFocus();
    }
}
