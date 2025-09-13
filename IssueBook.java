package com.lms.ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.lms.dao.BookDAO;
import com.lms.model.Book;

public class IssueBook extends JFrame {

    private JTextField bookIdField, studentField;
    private BookDAO bookDAO = new BookDAO();

    public IssueBook() {
        setTitle("Issue Book");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel bookId = new JLabel("Book ID:");
        bookId.setBounds(50, 50, 100, 25);
        add(bookId);

        bookIdField = new JTextField();
        bookIdField.setBounds(150, 50, 150, 25);
        add(bookIdField);

        JLabel student = new JLabel("Student Name:");
        student.setBounds(50, 90, 100, 25);
        add(student);

        studentField = new JTextField();
        studentField.setBounds(150, 90, 150, 25);
        add(studentField);

        JButton issueBtn = new JButton("Issue");
        issueBtn.setBounds(150, 130, 100, 30);
        add(issueBtn);

        issueBtn.addActionListener(e -> issueBook());

        setVisible(true);
    }

    private void issueBook() {
        int bookId = Integer.parseInt(bookIdField.getText());
        String studentName = studentField.getText();

       BookDAO bookDAO = new BookDAO();
Book book = bookDAO.getBookById(bookId);
        if (book != null && book.getQuantity() > 0) {
            bookDAO.issueBook(bookId);
            JOptionPane.showMessageDialog(this, "Book Issued to " + studentName);
        } else {
            JOptionPane.showMessageDialog(this, "Book Not Available!");
        }
    }
}
