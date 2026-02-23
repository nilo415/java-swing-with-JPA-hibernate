package br.unigran.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class Main extends JFrame {

    private JButton btnCadastroCliente;
    private JButton btnCadastroProduto;
    private JButton btnSair;

    public Main() {
        super("My first system !");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initUi();
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setExtendedState(MAXIMIZED_BOTH);
    }


    private void initUi() {
        // Fundo cinza “calmo”
        Color bg = new Color(54,54,54);
        getContentPane().setBackground(bg);
        setLayout(new GridBagLayout()); // centraliza o "card" no meio

        // Card branco central
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xDDDDDD)),
                new EmptyBorder(24, 24, 24, 24)
        ));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Sistema - Tela Principal");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        title.setForeground(new Color(0x222222));

        JLabel subtitle = new JLabel("Escolha uma opção:");
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setBorder(new EmptyBorder(8, 0, 18, 0));
        subtitle.setForeground(new Color(0x666666));

        btnCadastroCliente = new JButton("Cadastro Clientes");
        btnCadastroProduto = new JButton("Cadastro Produto");
        btnSair = new JButton("Sair");

        // Botões com tamanho consistente
        Dimension btnSize = new Dimension(240, 40);
        for (JButton b : new JButton[]{btnCadastroCliente, btnCadastroProduto, btnSair}) {
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            b.setMaximumSize(btnSize);
            b.setPreferredSize(btnSize);
            b.setFocusPainted(false);
        }

        // Espaçamento vertical
        card.add(title);
        card.add(subtitle);
        card.add(btnCadastroCliente);
        card.add(Box.createVerticalStrut(10));
        card.add(btnCadastroProduto);
        card.add(Box.createVerticalStrut(18));
        card.add(btnSair);

        // Centraliza o card na janela
        add(card, new GridBagConstraints());
    }

    // Hooks pro controller
    public void addCadastroClienteListener(ActionListener al) {
        btnCadastroCliente.addActionListener(al);
    }

    public void addCadastroProdutoListener(ActionListener al) {
        btnCadastroProduto.addActionListener(al);
    }

    public void addSairListener(ActionListener al) {
        btnSair.addActionListener(al);
    }
}
