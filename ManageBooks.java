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

import com.lms.dao.BookDAO;
import com.lms.model.Book;

public class ManageBooks extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private JTextField titleField, authorField, publisherField, qtyField;
    private BookDAO bookDAO = new BookDAO();

    public ManageBooks() {
        setTitle("Manage Books");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Title:");
        title.setBounds(20, 20, 50, 25);
        add(title);

        titleField = new JTextField();
        titleField.setBounds(70, 20, 150, 25);
        add(titleField);

        JLabel author = new JLabel("Author:");
        author.setBounds(240, 20, 60, 25);
        add(author);

        authorField = new JTextField();
        authorField.setBounds(300, 20, 150, 25);
        add(authorField);

        JLabel publisher = new JLabel("Publisher:");
        publisher.setBounds(470, 20, 70, 25);
        add(publisher);

        publisherField = new JTextField();
        publisherField.setBounds(540, 20, 120, 25);
        add(publisherField);

        JLabel qty = new JLabel("Qty:");
        qty.setBounds(20, 60, 50, 25);
        add(qty);

        qtyField = new JTextField();
        qtyField.setBounds(70, 60, 80, 25);
        add(qtyField);

        JButton addBtn = new JButton("Add Book");
        addBtn.setBounds(170, 60, 120, 25);
        add(addBtn);

        addBtn.addActionListener(e -> addBook());

        table = new JTable();
        model = new DefaultTableModel(new String[]{"ID", "Title", "Author", "Publisher", "Qty"}, 0);
        table.setModel(model);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 100, 640, 250);
        add(scroll);

        loadBooks();
        setVisible(true);
    }

    private void loadBooks() {
        model.setRowCount(0);
        List<Book> list = bookDAO.getAllBooks();
        for (Book b : list) {
            model.addRow(new Object[]{b.getId(), b.getTitle(), b.getAuthor(), b.getPublisher(), b.getQuantity()});
        }
    }

    private void addBook() {
        String title = titleField.getText();
        String author = authorField.getText();
        String publisher = publisherField.getText();
        int qty = Integer.parseInt(qtyField.getText());

        Book book = new Book(title, author, publisher, qty);
        bookDAO.addBook(book);

        JOptionPane.showMessageDialog(this, "Book Added!");
        loadBooks();
    }
}
