package com.attendance;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class ViewAttendanceFrame extends JFrame implements ActionListener {

    JTable table;
    JButton btnBack, btnRefresh;
    DefaultTableModel model;

    public ViewAttendanceFrame() {
        setTitle("View Attendance Records");
        setSize(600, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblTitle = new JLabel("Attendance Records");
        lblTitle.setBounds(220, 10, 200, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblTitle);

        // Table setup
        String[] columns = {"ID", "Student Name", "Status", "Date"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 60, 480, 200);
        add(sp);

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(150, 290, 100, 30);
        add(btnRefresh);

        btnBack = new JButton("Back");
        btnBack.setBounds(300, 290, 100, 30);
        add(btnBack);

        btnRefresh.addActionListener(this);
        btnBack.addActionListener(this);

        loadData();
    }

    // Load data from DB
    private void loadData() {
        model.setRowCount(0); // Clear old data
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM attendance ORDER BY id DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("student_name"),
                    rs.getString("status"),
                    rs.getDate("date")
                };
                model.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBack) {
            dispose();
            new DashBoardFrame().setVisible(true);
        } else if (e.getSource() == btnRefresh) {
            loadData();
        }
    }

    public static void main(String[] args) {
        new ViewAttendanceFrame().setVisible(true);
    }
}
