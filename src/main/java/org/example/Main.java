package org.example;

import ui.LoginFrame; // Assure-toi que LoginFrame est bien dans le package ui

public class Main {

    public static void main(String[] args) {
        // Lancer l'interface Swing sur le thread EDT
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginFrame(); // ouvre la fenêtre de connexion
        });
    }
}

