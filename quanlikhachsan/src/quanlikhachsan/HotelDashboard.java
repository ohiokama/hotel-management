package quanlikhachsan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HotelDashboard extends JFrame {

    private JTable roomTable;
    private DefaultTableModel model;
    private JTextField searchField;

    public HotelDashboard() {
        setTitle("Hotel Management System");
        setSize(950, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columnNames = {"Room No", "Type", "Price", "Status", "Guest"};
        Object[][] data = {
            {"101", "Single", "50", "Available", ""},
            {"102", "Double", "80", "Booked", "Alice"},
            {"201", "Suite", "150", "Available", ""},
        };

        model = new DefaultTableModel(data, columnNames);
        roomTable = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(roomTable);

        // Top Panel (Search)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(20);
        JButton searchBtn = new JButton("🔍 Search Room");
        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(searchBtn);

        // Bottom Panel (Buttons)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton bookBtn = new JButton("🛏 Book");
        JButton checkoutBtn = new JButton("🚪 Checkout");
        JButton addBtn = new JButton("➕ Add Room");
        JButton editBtn = new JButton("✏️ Edit Room");
        JButton deleteBtn = new JButton("🗑 Delete Room");

        bottomPanel.add(bookBtn);
        bottomPanel.add(checkoutBtn);
        bottomPanel.add(addBtn);
        bottomPanel.add(editBtn);
        bottomPanel.add(deleteBtn);

        // Add Room
        addBtn.addActionListener(e -> {
            String roomNo = JOptionPane.showInputDialog("Enter Room No:");
            String type = JOptionPane.showInputDialog("Enter Room Type:");
            String price = JOptionPane.showInputDialog("Enter Price:");
            if (roomNo != null && type != null && price != null) {
                model.addRow(new Object[]{roomNo, type, price, "Available", ""});
            }
        });

        // Edit Room
        editBtn.addActionListener(e -> {
            int row = roomTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a room to edit!");
                return;
            }
            String roomNo = JOptionPane.showInputDialog("Edit Room No:", model.getValueAt(row, 0));
            String type = JOptionPane.showInputDialog("Edit Type:", model.getValueAt(row, 1));
            String price = JOptionPane.showInputDialog("Edit Price:", model.getValueAt(row, 2));
            model.setValueAt(roomNo, row, 0);
            model.setValueAt(type, row, 1);
            model.setValueAt(price, row, 2);
        });

        // Delete Room
        deleteBtn.addActionListener(e -> {
            int row = roomTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a room to delete!");
                return;
            }
            model.removeRow(row);
        });

        // Book Room
        bookBtn.addActionListener(e -> {
            int row = roomTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a room to book!");
                return;
            }
            if (model.getValueAt(row, 3).toString().equals("Booked")) {
                JOptionPane.showMessageDialog(this, "Room is already booked!");
                return;
            }
            String guest = JOptionPane.showInputDialog("Enter Guest Name:");
            if (guest != null) {
                model.setValueAt("Booked", row, 3);
                model.setValueAt(guest, row, 4);
            }
        });

        // Checkout Room
        checkoutBtn.addActionListener(e -> {
            int row = roomTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a room to checkout!");
                return;
            }
            model.setValueAt("Available", row, 3);
            model.setValueAt("", row, 4);
        });

        // Search Room
        searchBtn.addActionListener(e -> {
            String keyword = searchField.getText().toLowerCase();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a keyword to search!");
                return;
            }
            for (int i = 0; i < model.getRowCount(); i++) {
                String roomNo = model.getValueAt(i, 0).toString().toLowerCase();
                String type = model.getValueAt(i, 1).toString().toLowerCase();
                if (roomNo.contains(keyword) || type.contains(keyword)) {
                    roomTable.setRowSelectionInterval(i, i);
                    roomTable.scrollRectToVisible(roomTable.getCellRect(i, 0, true));
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "No room found with keyword: " + keyword);
        });

        // Layout
        setLayout(new BorderLayout(10, 10));
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
