
	package com.attendance;

	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;
	import java.sql.*;
	import java.time.LocalDate;

	public class AddAttendanceFrame extends JFrame implements ActionListener {

	    JLabel lblTitle, lblStudent, lblStatus, lblDate;
	    JTextField txtStudent, txtDate;
	    JComboBox<String> cmbStatus;
	    JButton btnSave, btnBack;

	    public AddAttendanceFrame() {
	        setTitle("Add Attendance");
	        setSize(400, 300);
	        setLayout(null);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

	        lblTitle = new JLabel("Mark Student Attendance");
	        lblTitle.setBounds(80, 20, 250, 30);
	        lblTitle.setFont(new Font("Arial", Font.BOLD, 15));
	        add(lblTitle);

	        lblStudent = new JLabel("Student Name:");
	        lblStudent.setBounds(50, 70, 120, 25);
	        add(lblStudent);

	        txtStudent = new JTextField();
	        txtStudent.setBounds(180, 70, 150, 25);
	        add(txtStudent);

	        lblStatus = new JLabel("Status:");
	        lblStatus.setBounds(50, 110, 120, 25);
	        add(lblStatus);

	        cmbStatus = new JComboBox<>(new String[]{"Present", "Absent"});
	        cmbStatus.setBounds(180, 110, 150, 25);
	        add(cmbStatus);

	        lblDate = new JLabel("Date:");
	        lblDate.setBounds(50, 150, 120, 25);
	        add(lblDate);

	        txtDate = new JTextField(LocalDate.now().toString());
	        txtDate.setBounds(180, 150, 150, 25);
	        add(txtDate);

	        btnSave = new JButton("Save");
	        btnSave.setBounds(80, 200, 100, 30);
	        add(btnSave);

	        btnBack = new JButton("Back");
	        btnBack.setBounds(200, 200, 100, 30);
	        add(btnBack);

	        btnSave.addActionListener(this);
	        btnBack.addActionListener(this);
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        if (e.getSource() == btnSave) {
	            saveAttendance();
	        } else if (e.getSource() == btnBack) {
	            dispose();
	            new DashBoardFrame().setVisible(true);
	        }
	    }

	    private void saveAttendance() {
	        String student = txtStudent.getText();
	        String status = cmbStatus.getSelectedItem().toString();
	        String date = txtDate.getText();

	        if (student.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Enter Student Name!");
	            return;
	        }

	        try (Connection conn = DBConnection.getConnection()) {
	            String sql = "INSERT INTO attendance(student_name, status, date) VALUES (?, ?, ?)";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setString(1, student);
	            ps.setString(2, status);
	            ps.setString(3, date);
	            ps.executeUpdate();

	            JOptionPane.showMessageDialog(this, "Attendance Saved Successfully!");
	            txtStudent.setText("");
	            cmbStatus.setSelectedIndex(0);
	        } catch (Exception ex) {
	            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
	        }
	    }

	    public static void main(String[] args) {
	        new AddAttendanceFrame().setVisible(true);
	    }
	}

