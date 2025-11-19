package gui;

import service.AdminService;
import model.User;
import model.Appointment;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminGUI extends JFrame {
    private AdminService adminService;
    private MainMenuGUI mainMenu;

    public AdminGUI(AdminService adminService, MainMenuGUI mainMenu) {
        this.adminService = adminService;
        this.mainMenu = mainMenu;
        setTitle("Admin Dashboard");
        setSize(500, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        JButton manageDoctorsBtn = new JButton("Manage Doctors");
        JButton viewPatientsBtn = new JButton("View Patients");
        JButton viewAppointmentsBtn = new JButton("View Appointments");
        JButton cancelAppointmentBtn = new JButton("Cancel Appointment");
        JButton reportBtn = new JButton("Generate Doctor Report");
        JButton logoutBtn = new JButton("Logout");

        manageDoctorsBtn.addActionListener(e -> manageDoctors());
        viewPatientsBtn.addActionListener(e -> viewPatients());
        viewAppointmentsBtn.addActionListener(e -> viewAppointments());
        cancelAppointmentBtn.addActionListener(e -> cancelAppointment());
        reportBtn.addActionListener(e -> generateDoctorReport());
        logoutBtn.addActionListener(e -> { dispose(); mainMenu.setVisible(true); });

        panel.add(manageDoctorsBtn);
        panel.add(viewPatientsBtn);
        panel.add(viewAppointmentsBtn);
        panel.add(cancelAppointmentBtn);
        panel.add(reportBtn);
        panel.add(logoutBtn);
        add(panel);
    }

    private void manageDoctors() {
        List<User> doctors = adminService.viewAllDoctors();
        String[] columnNames = {"ID", "Name", "Role", "Specialization", "Phone"};
        Object[][] data = new Object[doctors.size()][5];
        for (int i = 0; i < doctors.size(); i++) {
            User d = doctors.get(i);
            data[i][0] = d.getId();
            data[i][1] = d.getName();
            data[i][2] = d.getRole();
            data[i][3] = d.getSpecialization();
            data[i][4] = d.getPhone();
        }
        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        JOptionPane.showMessageDialog(this, scrollPane, "Doctors", JOptionPane.INFORMATION_MESSAGE);
    }

    private void viewPatients() {
        List<User> patients = adminService.viewAllPatients();
        String[] columnNames = {"ID", "Name", "Role"};
        Object[][] data = new Object[patients.size()][3];
        for (int i = 0; i < patients.size(); i++) {
            User p = patients.get(i);
            data[i][0] = p.getId();
            data[i][1] = p.getName();
            data[i][2] = p.getRole();
        }
        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        JOptionPane.showMessageDialog(this, scrollPane, "Patients", JOptionPane.INFORMATION_MESSAGE);
    }

    private void viewAppointments() {
        List<Appointment> appts = adminService.viewAllAppointments();
        String[] columnNames = {"ID", "Patient ID", "Doctor ID", "Time Slot", "Status"};
        Object[][] data = new Object[appts.size()][5];
        for (int i = 0; i < appts.size(); i++) {
            Appointment a = appts.get(i);
            data[i][0] = a.getId();
            data[i][1] = a.getPatientId();
            data[i][2] = a.getDoctorId();
            data[i][3] = a.getTimeSlot();
            data[i][4] = a.getStatus();
        }
        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        JOptionPane.showMessageDialog(this, scrollPane, "Appointments", JOptionPane.INFORMATION_MESSAGE);
    }

    private void cancelAppointment() {
        String input = JOptionPane.showInputDialog(this, "Enter appointment ID to cancel:");
        if (input != null) {
            try {
                int id = Integer.parseInt(input);
                boolean success = adminService.cancelAppointment(id);
                JOptionPane.showMessageDialog(this, success ? "Appointment cancelled." : "Failed to cancel appointment.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid ID.");
            }
        }
    }

    private void generateDoctorReport() {
        String input = JOptionPane.showInputDialog(this, "Enter doctor ID for report:");
        if (input != null) {
            try {
                int id = Integer.parseInt(input);
                int total = adminService.getTotalAppointmentsPerDoctor(id);
                JOptionPane.showMessageDialog(this, "Total appointments for doctor ID " + id + ": " + total);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid ID.");
            }
        }
    }
} 