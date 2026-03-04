package br.unigran.view;

import javax.swing.*;
import java.awt.event.ActionListener;

public class ProductRegister extends JDialog {

    private JTextField txtCodigo, txtNome, txtDescricao, txtPreco, txtQuantidade, txtCategoria;
    private JButton btnSalvar, btnCancelar;

    public ProductRegister(boolean modal) {
        setModal(modal);
        setTitle("Cadastro de Produto");
        setSize(400, 350);
        setLayout(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        init();
    }

    public br.unigran.models.Produto getDados() {
        br.unigran.models.Produto p = new br.unigran.models.Produto();
        p.setCodigo(txtCodigo.getText());
        p.setNome(txtNome.getText());
        p.setDescricao(txtDescricao.getText());
        p.setPreco(Double.valueOf(txtPreco.getText()));
        p.setQuantidade(Integer.valueOf(txtQuantidade.getText()));
        p.setCategoria(txtCategoria.getText());
        return p;
    }

    private void init() {
        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(20, 20, 100, 25);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(120, 20, 200, 25);
        add(txtCodigo);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 60, 100, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(120, 60, 200, 25);
        add(txtNome);

        JLabel lblDescricao = new JLabel("Descrição:");
        lblDescricao.setBounds(20, 100, 100, 25);
        add(lblDescricao);

        txtDescricao = new JTextField();
        txtDescricao.setBounds(120, 100, 200, 25);
        add(txtDescricao);

        JLabel lblPreco = new JLabel("Preço:");
        lblPreco.setBounds(20, 140, 100, 25);
        add(lblPreco);

        txtPreco = new JTextField();
        txtPreco.setBounds(120, 140, 200, 25);
        add(txtPreco);

        JLabel lblQuantidade = new JLabel("Quantidade:");
        lblQuantidade.setBounds(20, 180, 100, 25);
        add(lblQuantidade);

        txtQuantidade = new JTextField();
        txtQuantidade.setBounds(120, 180, 200, 25);
        add(txtQuantidade);

        JLabel lblCategoria = new JLabel("Categoria:");
        lblCategoria.setBounds(20, 220, 100, 25);
        add(lblCategoria);

        txtCategoria = new JTextField();
        txtCategoria.setBounds(120, 220, 200, 25);
        add(txtCategoria);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(80, 260, 100, 30);
        add(btnSalvar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(200, 260, 100, 30);
        add(btnCancelar);
    }

    public void addSalvarListener(ActionListener al) { btnSalvar.addActionListener(al); }
    public void addCancelarListener(ActionListener al) { btnCancelar.addActionListener(al); }
}
