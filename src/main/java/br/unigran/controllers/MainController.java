package br.unigran.controllers;

import br.unigran.view.Main;
import br.unigran.models.ClientRegister;
import br.unigran.models.ProductRegister;

public class MainController {

    private final Main view;

    public MainController(Main view) {
        this.view = view;
        bind();
    }

    private void bind() {
        view.addCadastroClienteListener(e -> {
            ClientRegister tela = new ClientRegister(true);
            new ClientController(tela);   // liga os botões salvar/cancelar
            tela.setVisible(true);        // só mostra depois de ligar
        });

        view.addCadastroProdutoListener(e -> {
            ProductRegister tela = new ProductRegister(true);
            new ProductController(tela);   // FALTAVA ISSO
            tela.setVisible(true);
        });

        view.addSairListener(e -> {
            view.dispose();       // fecha a janela
            System.exit(0);       // encerra a aplicação (opcional)
        });
    }
}
