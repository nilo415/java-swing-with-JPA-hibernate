package br.unigran.view;

import br.unigran.controllers.MainController;

import javax.swing.*;

public class SystemClass {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // se falhar, fica com o padrão mesmo
            }

            Main mainView = new Main();
            new MainController(mainView);
            mainView.setVisible(true);
        });
    }
}
