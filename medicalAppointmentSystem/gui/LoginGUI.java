package gui;

import service.AuthService;
import service.AdminService;
import service.PatientService;
import model.User;
import javax.swing.*;
import java.awt.*;

public class LoginGUI extends JFrame {
    private AuthService authService;
    private AdminService adminService;
    private PatientService patientService;
    private MainMenuGUI mainMenu;
    private boolean isRegisterMode;

    public LoginGUI(AuthService authService, AdminService adminService, PatientService patientService, MainMenuGUI mainMenu) {
        this(authService, adminService, patientService, mainMenu, false);
    }

    public LoginGUI(AuthService authService, AdminService adminService, PatientService patientService, MainMenuGUI mainMenu, boolean isRegisterMode) {
        this.authService = authService;
        this.adminService = adminService;
        this.patientService = patientService;
        this.mainMenu = mainMenu;
        this.isRegisterMode = isRegisterMode;
        setTitle(isRegisterMode ? "Register" : "Login");
        setSize(350, 250);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        JLabel roleLabel = new JLabel("Role:");
        JComboBox<String> roleBox = new JComboBox<>(new String[]{"admin", "patient", "doctor"});
        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JLabel specializationLabel = new JLabel("Specialization:");
        JTextField specializationField = new JTextField();
        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField();
        specializationLabel.setVisible(false);
        specializationField.setVisible(false);
        phoneLabel.setVisible(false);
        phoneField.setVisible(false);
        JButton submitBtn = new JButton(isRegisterMode ? "Register" : "Login");
        JButton backBtn = new JButton("Back");
        JLabel msgLabel = new JLabel("");

        roleBox.addActionListener(e -> {
            String role = (String) roleBox.getSelectedItem();
            boolean isDoctor = "doctor".equals(role);
            boolean showExtra = isRegisterMode && isDoctor;
            specializationLabel.setVisible(showExtra);
            specializationField.setVisible(showExtra);
            phoneLabel.setVisible(showExtra);
            phoneField.setVisible(showExtra);
            panel.revalidate();
            panel.repaint();
        });

        submitBtn.addActionListener(e -> {
            String role = (String) roleBox.getSelectedItem();
            String username = userField.getText();
            String password = new String(passField.getPassword());
            String specialization = specializationField.getText();
            String phone = phoneField.getText();
            if (isRegisterMode) {
                boolean success;
                if (role.equals("admin")) {
                    success = authService.registerAdmin(username, password);
                } else if (role.equals("doctor")) {
                    if (specialization.isEmpty() || phone.isEmpty()) {
                        msgLabel.setText("Specialization and phone required for doctor.");
                        return;
                    }
                    success = authService.registerDoctor(username, password, specialization, phone);
                } else {
                    success = authService.registerPatient(username, password);
                }
                msgLabel.setText(success ? "Registration successful!" : "Registration failed.");
            } else {
                User user;
                if (role.equals("admin")) {
                    user = authService.loginAdmin(username, password);
                } else if (role.equals("doctor")) {
                    user = authService.loginDoctor(username, password);
                } else {
                    user = authService.loginPatient(username, password);
                }
                if (user != null) {
                    msgLabel.setText("Login successful!");
                    dispose();
                    mainMenu.routeToDashboard(user);
                } else {
                    msgLabel.setText("Login failed.");
                }
            }
        });
        backBtn.addActionListener(e -> {
            dispose();
            mainMenu.setVisible(true);
        });

        panel.add(roleLabel); panel.add(roleBox);
        panel.add(userLabel); panel.add(userField);
        panel.add(passLabel); panel.add(passField);
        panel.add(specializationLabel); panel.add(specializationField);
        panel.add(phoneLabel); panel.add(phoneField);
        panel.add(submitBtn); panel.add(backBtn);
        panel.add(msgLabel);
        add(panel);
    }
} 