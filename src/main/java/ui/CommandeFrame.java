package ui;

import dao.CommandeDAO;
import entity.Commande;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CommandeFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private CommandeDAO commandeDAO = new CommandeDAO();

    public CommandeFrame(int clientId) {

        setTitle("Gestion des Commandes");
        setSize(900, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Client",
                        "Téléphone",
                        "Lieu livraison",
                        "Date",
                        "Statut",
                        "Total"
                }, 0
        );

        table = new JTable(model);
        loadCommandes();

        JButton btnRefresh = new JButton("🔄 Rafraîchir");
        JButton btnChangeStatus = new JButton("⚡ Changer statut");
        JButton btnDetails = new JButton("📄 Détails");

        btnRefresh.addActionListener(e -> loadCommandes());
        btnChangeStatus.addActionListener(e -> changerStatut());
        btnDetails.addActionListener(e -> voirDetails());

        JPanel panel = new JPanel();
        panel.add(btnRefresh);
        panel.add(btnChangeStatus);
        panel.add(btnDetails);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    private void loadCommandes() {
        model.setRowCount(0);

        List<Commande> commandes = commandeDAO.getAll();

        for (Commande c : commandes) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getClient().getNom() + " " + c.getClient().getPrenom(),
                    c.getClient().getTelephone(),
                    c.getLieuLivraison(),
                    c.getDateCommande(),
                    c.getStatut(),
                    c.getTotal()
            });
        }
    }

    private void changerStatut() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez une commande !");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        String statut = JOptionPane.showInputDialog(this,
                "Nouveau statut :", model.getValueAt(row, 5));

        if (statut != null && !statut.isBlank()) {
            commandeDAO.updateStatut(id, statut);
            loadCommandes();
        }
    }

    private void voirDetails() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        int id = (int) model.getValueAt(row, 0);
        JOptionPane.showMessageDialog(this,
                "📦 Détails de la commande " + id + "\n(Articles à afficher ici)");
    }
}
