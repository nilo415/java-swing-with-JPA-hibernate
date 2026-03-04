package br.unigran.controllers;

import br.unigran.view.ProductRegister;
import br.unigran.models.Produto;
import br.unigran.persistence.GenericDAO;
import javax.swing.JOptionPane;

public class ProductController {
    private final ProductRegister view;
    private final GenericDAO dao;

    public ProductController(ProductRegister view) {
        this.view = view;
        this.dao = new GenericDAO();
        bind();
    }

    private void bind() {
        view.addSalvarListener(e -> {
            try {
                Produto produto = view.getDados();
                dao.salvar(produto);
                JOptionPane.showMessageDialog(view, "Produto cadastrado com sucesso!");
                view.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Erro nos dados: " + ex.getMessage());
            }
        });

        view.addCancelarListener(e -> view.dispose());
    }
}