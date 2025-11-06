package com.attendance;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashBoardFrame extends JFrame implements ActionListener {
    JButton addBtn, viewBtn, logoutBtn;

    public DashBoardFrame() {
        setTitle("Teacher Dashboard - Attendance System");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Welcome to Attendance System");
        title.setBounds(60, 30, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 14));
        add(title);

        addBtn = new JButton("Add Attendance");
        addBtn.setBounds(100, 80, 180, 30);
        add(addBtn);

        viewBtn = new JButton("View Attendance");
        viewBtn.setBounds(100, 130, 180, 30);
        add(viewBtn);

        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(100, 180, 180, 30);
        add(logoutBtn);

        addBtn.addActionListener(this);
        viewBtn.addActionListener(this);
        logoutBtn.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
//            new AddAttendanceFrame().setVisible(true);
        } else if (e.getSource() == viewBtn) {
//            new ViewAttendanceFrame().setVisible(true);
        } else if (e.getSource() == logoutBtn) {
            dispose();  // close current
            new LoginFrame().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new DashBoardFrame().setVisible(true);
    }
}
