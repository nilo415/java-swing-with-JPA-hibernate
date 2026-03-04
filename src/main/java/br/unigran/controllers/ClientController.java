package br.unigran.controllers;

import br.unigran.view.ClientRegister;
import br.unigran.models.Cliente;
import br.unigran.persistence.GenericDAO;
import javax.swing.JOptionPane;

public class ClientController {
    private final ClientRegister view;
    private final GenericDAO dao;

    public ClientController(ClientRegister view) {
        this.view = view;
        this.dao = new GenericDAO();
        bind();
    }

    private void bind() {
        view.addSalvarListener(e -> {
            Cliente cliente = view.getDados();
            dao.salvar(cliente);
            JOptionPane.showMessageDialog(view, "Salvo no banco com sucesso!");
            view.dispose();
        });

        view.addCancelarListener(e -> view.dispose());
    }
}