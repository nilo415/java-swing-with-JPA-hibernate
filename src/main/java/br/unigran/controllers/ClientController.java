package br.unigran.controllers;
import br.unigran.models.ClientRegister;
import javax.swing.*;

public class ClientController {
    private final ClientRegister view;

    public ClientController(ClientRegister view) {
        this.view = view;
        bind();
    }
    private void bind() {
        view.addSalvarListener(e -> JOptionPane.showMessageDialog(view, "Salvo com sucesso!"));
        view.addCancelarListener(e -> {
            int resp = JOptionPane.showConfirmDialog(
                    view,
                    "Tem certeza que deseja cancelar?",
                    "Confirmar",
                    JOptionPane.YES_NO_CANCEL_OPTION
            );

            if (resp == JOptionPane.YES_OPTION) {
                view.dispose(); // ou view.limparCampos(); view.dispose();
            }
        });

    }
}
