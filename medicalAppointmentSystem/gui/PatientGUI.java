package gui;

import service.PatientService;
import model.User;
import model.Appointment;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PatientGUI extends JFrame {
    private PatientService patientService;
    private User patient;
    private MainMenuGUI mainMenu;

    public PatientGUI(PatientService patientService, User patient, MainMenuGUI mainMenu) {
        this.patientService = patientService;
        this.patient = patient;
        this.mainMenu = mainMenu;
        setTitle("Patient Dashboard");
        setSize(500, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));
        JButton viewDoctorsBtn = new JButton("View All Doctors");
        JButton filterDoctorsBtn = new JButton("Filter Doctors by Specialization");
        JButton bookApptBtn = new JButton("Book Appointment");
        JButton cancelApptBtn = new JButton("Cancel Appointment");
        JButton updateApptBtn = new JButton("Update Appointment");
        JButton viewHistoryBtn = new JButton("View Appointment History");
        JButton updateProfileBtn = new JButton("Update Profile");
        JButton logoutBtn = new JButton("Logout");

        viewDoctorsBtn.addActionListener(e -> viewAllDoctors());
        filterDoctorsBtn.addActionListener(e -> filterDoctorsBySpecialization());
        bookApptBtn.addActionListener(e -> bookAppointment());
        cancelApptBtn.addActionListener(e -> cancelAppointment());
        updateApptBtn.addActionListener(e -> updateAppointment());
        viewHistoryBtn.addActionListener(e -> viewAppointmentHistory());
        updateProfileBtn.addActionListener(e -> updateProfile());
        logoutBtn.addActionListener(e -> { dispose(); mainMenu.setVisible(true); });

        panel.add(viewDoctorsBtn);
        panel.add(filterDoctorsBtn);
        panel.add(bookApptBtn);
        panel.add(cancelApptBtn);
        panel.add(updateApptBtn);
        panel.add(viewHistoryBtn);
        panel.add(updateProfileBtn);
        panel.add(logoutBtn);
        add(panel);
    }

    private void viewAllDoctors() {
        List<User> doctors = patientService.viewAllDoctors();
        String[] columnNames = {"ID", "Name", "Specialization", "Phone"};
        Object[][] data = new Object[doctors.size()][4];
        for (int i = 0; i < doctors.size(); i++) {
            User d = doctors.get(i);
            data[i][0] = d.getId();
            data[i][1] = d.getName();
            data[i][2] = d.getSpecialization();
            data[i][3] = d.getPhone();
        }
        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        JOptionPane.showMessageDialog(this, scrollPane, "Doctors", JOptionPane.INFORMATION_MESSAGE);
    }

    private void filterDoctorsBySpecialization() {
        String specialization = JOptionPane.showInputDialog(this, "Enter specialization:");
        if (specialization != null) {
            List<User> doctors = patientService.filterDoctorsBySpecialization(specialization);
            String[] columnNames = {"ID", "Name", "Specialization", "Phone"};
            Object[][] data = new Object[doctors.size()][4];
            for (int i = 0; i < doctors.size(); i++) {
                User d = doctors.get(i);
                data[i][0] = d.getId();
                data[i][1] = d.getName();
                data[i][2] = d.getSpecialization();
                data[i][3] = d.getPhone();
            }
            JTable table = new JTable(data, columnNames);
            JScrollPane scrollPane = new JScrollPane(table);
            table.setFillsViewportHeight(true);
            JOptionPane.showMessageDialog(this, scrollPane, "Doctors", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void bookAppointment() {
        String doctorIdStr = JOptionPane.showInputDialog(this, "Enter doctor ID:");
        String timeSlot = JOptionPane.showInputDialog(this, "Enter time slot (e.g., 2024-06-01 10:00):");
        if (doctorIdStr != null && timeSlot != null) {
            try {
                int doctorId = Integer.parseInt(doctorIdStr);
                boolean success = patientService.bookAppointment(patient.getId(), doctorId, timeSlot);
                JOptionPane.showMessageDialog(this, success ? "Appointment booked successfully." : "Failed to book appointment.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid doctor ID.");
            }
        }
    }

    private void cancelAppointment() {
        String apptIdStr = JOptionPane.showInputDialog(this, "Enter appointment ID to cancel:");
        if (apptIdStr != null) {
            try {
                int id = Integer.parseInt(apptIdStr);
                boolean success = patientService.cancelAppointment(id);
                JOptionPane.showMessageDialog(this, success ? "Appointment cancelled." : "Failed to cancel appointment.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid appointment ID.");
            }
        }
    }

    private void updateAppointment() {
        String apptIdStr = JOptionPane.showInputDialog(this, "Enter appointment ID to update:");
        String newTimeSlot = JOptionPane.showInputDialog(this, "Enter new time slot:");
        if (apptIdStr != null && newTimeSlot != null) {
            try {
                int id = Integer.parseInt(apptIdStr);
                boolean success = patientService.updateAppointment(id, newTimeSlot);
                JOptionPane.showMessageDialog(this, success ? "Appointment updated." : "Failed to update appointment.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid appointment ID.");
            }
        }
    }

    private void viewAppointmentHistory() {
        List<Appointment> appts = patientService.viewAppointmentHistory(patient.getId());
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
        JOptionPane.showMessageDialog(this, scrollPane, "Appointment History", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateProfile() {
        String newName = JOptionPane.showInputDialog(this, "Enter new name:");
        String newPassword = JOptionPane.showInputDialog(this, "Enter new password:");
        if (newName != null && newPassword != null) {
            boolean success = patientService.updateProfile(patient.getId(), newName, newPassword);
            JOptionPane.showMessageDialog(this, success ? "Profile updated." : "Failed to update profile.");
        }
    }
} 