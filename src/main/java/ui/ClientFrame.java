package ui;

import dao.ClientDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ClientFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private ClientDAO clientDAO = new ClientDAO();

    public ClientFrame() {

        setTitle("Clients ayant passé commande");
        setSize(900, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Nom",
                        "Prénom",
                        "WhatsApp",
                        "Téléphone",
                        "Lieu de livraison",
                        "Nb commandes"
                }, 0
        );

        table = new JTable(model);
        loadClients();

        JButton btnVoir = new JButton("📦 Voir commandes");
        btnVoir.addActionListener(e -> voirCommandes());

        JPanel panel = new JPanel();
        panel.add(btnVoir);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    private void loadClients() {
        model.setRowCount(0);
        for (Object[] row : clientDAO.getClientsAvecCommandes()) {
            model.addRow(row);
        }
    }

    private void voirCommandes() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un client !");
            return;
        }

        int clientId = (int) model.getValueAt(row, 0);
        new CommandeFrame(clientId);
    }
}
