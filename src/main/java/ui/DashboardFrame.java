package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private final int clientId;

    public DashboardFrame(int clientId) {
        this.clientId = clientId;

        setTitle("Dashboard Admin");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JButton btnArticles = new JButton("🛍️ Gérer Articles");
        JButton btnCommandes = new JButton("📦 Commandes Clients");
        JButton btnLogout = new JButton("🚪 Déconnexion");

        btnArticles.addActionListener(e -> new ArticleFrame());
        btnCommandes.addActionListener(e -> new CommandeFrame(clientId));
        btnLogout.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        panel.add(btnArticles);
        panel.add(btnCommandes);
        panel.add(btnLogout);

        setContentPane(panel);
        setVisible(true);
    }
}
