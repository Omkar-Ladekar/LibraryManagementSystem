package com.lms.ui;

import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.lms.dao.UserDAO;
import com.lms.model.User;

public class ManageUsers extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private JTextField usernameField, passwordField, roleField;
    private UserDAO userDAO = new UserDAO();

    public ManageUsers() {
        setTitle("Manage Users");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel username = new JLabel("Username:");
        username.setBounds(20, 20, 80, 25);
        add(username);

        usernameField = new JTextField();
        usernameField.setBounds(100, 20, 150, 25);
        add(usernameField);

        JLabel password = new JLabel("Password:");
        password.setBounds(270, 20, 80, 25);
        add(password);

        passwordField = new JTextField();
        passwordField.setBounds(350, 20, 120, 25);
        add(passwordField);

        JLabel role = new JLabel("Role:");
        role.setBounds(20, 60, 80, 25);
        add(role);

        roleField = new JTextField();
        roleField.setBounds(100, 60, 150, 25);
        add(roleField);

        JButton addBtn = new JButton("Add User");
        addBtn.setBounds(270, 60, 100, 25);
        add(addBtn);

        addBtn.addActionListener(e -> addUser());

        table = new JTable();
        model = new DefaultTableModel(new String[]{"ID", "Username", "Role"}, 0);
        table.setModel(model);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 100, 540, 200);
        add(scroll);

        loadUsers();
        setVisible(true);
    }

    private void loadUsers() {
        model.setRowCount(0);
        List<User> list = userDAO.getAllUsers();
        for (User u : list) {
            model.addRow(new Object[]{u.getId(), u.getUsername(), u.getRole()});
        }
    }

    private void addUser() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String role = roleField.getText();

        User user = new User(username, password, role);
        userDAO.addUser(user);

        JOptionPane.showMessageDialog(this, "User Added!");
        loadUsers();
    }
}
