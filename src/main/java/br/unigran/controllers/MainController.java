package br.unigran.controllers;

import br.unigran.view.Main;
import br.unigran.view.ClientRegister;
import br.unigran.view.ProductRegister;

public class MainController {

    private final Main view;

    public MainController(Main view) {
        this.view = view;
        bind();
    }

    private void bind() {
        view.addCadastroClienteListener(e -> {
            ClientRegister tela = new ClientRegister(true);
            new ClientController(tela);
            tela.setVisible(true);
        });

        view.addCadastroProdutoListener(e -> {
            ProductRegister tela = new ProductRegister(true);
            new ProductController(tela);
            tela.setVisible(true);
        });

        view.addSairListener(e -> {
            view.dispose();
            System.exit(0);
        });
    }
}
