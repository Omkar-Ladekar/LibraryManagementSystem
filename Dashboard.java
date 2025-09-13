package com.lms.ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import com.lms.model.User;

public class Dashboard extends JFrame {

    public Dashboard(User user) {
        setTitle("Library Management System - Dashboard");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel welcome = new JLabel("Welcome, " + user.getUsername());
        welcome.setBounds(200, 30, 300, 30);
        add(welcome);

        JButton manageBooksBtn = new JButton("Manage Books");
        manageBooksBtn.setBounds(200, 100, 200, 40);
        add(manageBooksBtn);

        JButton manageUsersBtn = new JButton("Manage Users");
        manageUsersBtn.setBounds(200, 160, 200, 40);
        add(manageUsersBtn);

        JButton issueBookBtn = new JButton("Issue / Return Books");
        issueBookBtn.setBounds(200, 220, 200, 40);
        add(issueBookBtn);

        manageBooksBtn.addActionListener(e -> new ManageBooks());
        manageUsersBtn.addActionListener(e -> new ManageUsers());
        issueBookBtn.addActionListener(e -> new IssueBook());

        setVisible(true);
    }
}
