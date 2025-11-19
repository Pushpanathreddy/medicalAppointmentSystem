package gui;

import model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DoctorGUI extends JFrame {
    private User doctor;
    private MainMenuGUI mainMenu;

    public DoctorGUI(User doctor, MainMenuGUI mainMenu) {
        this.doctor = doctor;
        this.mainMenu = mainMenu;
        setTitle("Doctor Dashboard");
        setSize(400, 200);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JLabel welcomeLabel = new JLabel("Welcome, Dr. " + doctor.getName() + "!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                mainMenu.setVisible(true);
            }
        });
        panel.add(welcomeLabel, BorderLayout.CENTER);
        panel.add(logoutBtn, BorderLayout.SOUTH);
        add(panel);
    }
} 