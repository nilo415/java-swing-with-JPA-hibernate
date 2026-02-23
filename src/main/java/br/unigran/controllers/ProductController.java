package br.unigran.controllers;

import br.unigran.models.ProductRegister;

import javax.swing.*;

public class ProductController {
    private final ProductRegister view;

    public ProductController(ProductRegister view) {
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
