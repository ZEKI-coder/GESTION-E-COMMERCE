package ui;

import dao.AdminDAO;
import entity.Admin;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtTelephone;
    private JPasswordField txtPassword;

    public LoginFrame() {
        setTitle("Admin - Connexion");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        txtTelephone = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnLogin = new JButton("Se connecter");

        panel.add(new JLabel("Téléphone"));
        panel.add(txtTelephone);
        panel.add(new JLabel("Mot de passe"));
        panel.add(txtPassword);

        add(panel, BorderLayout.CENTER);
        add(btnLogin, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {
        String tel = txtTelephone.getText();
        String pwd = new String(txtPassword.getPassword());

        Admin admin = new AdminDAO().login(tel, pwd);

        if (admin != null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Bienvenue " + admin.getNom()
            );

            // ✅ CORRECTION ICI
            new DashboardFrame(admin.getId());

            dispose();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Identifiants incorrects",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
