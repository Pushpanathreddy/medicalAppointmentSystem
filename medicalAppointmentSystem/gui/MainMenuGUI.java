package gui;

import service.AuthService;
import service.AdminService;
import service.PatientService;
import model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenuGUI extends JFrame {
    private AuthService authService;
    private AdminService adminService;
    private PatientService patientService;

    public MainMenuGUI(AuthService authService, AdminService adminService, PatientService patientService) {
        this.authService = authService;
        this.adminService = adminService;
        this.patientService = patientService;
        setTitle("Medical Appointment System");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton exitBtn = new JButton("Exit");

        loginBtn.addActionListener(e -> {
            new LoginGUI(authService, adminService, patientService, this).setVisible(true);
            setVisible(false);
        });
        registerBtn.addActionListener(e -> {
            new LoginGUI(authService, adminService, patientService, this, true).setVisible(true);
            setVisible(false);
        });
        exitBtn.addActionListener(e -> System.exit(0));

        panel.add(loginBtn);
        panel.add(registerBtn);
        panel.add(exitBtn);
        add(panel);
    }

    public void routeToDashboard(User user) {
        if (user.getRole().equals("admin")) {
            new AdminGUI(adminService, this).setVisible(true);
        } else if (user.getRole().equals("patient")) {
            new PatientGUI(patientService, user, this).setVisible(true);
        } else if (user.getRole().equals("doctor")) {
            new DoctorGUI(user, this).setVisible(true);
        }
        setVisible(false);
    }
} 