package br.unigran.view;

import javax.swing.*;
import java.awt.event.ActionListener;

public class ClientRegister extends JDialog {

    // Atributos declarados aqui para serem acessíveis em outros métodos
    private JTextField txtCodigo, txtNome, txtCpf, txtTelefone, txtEmail, txtEndereco;
    private JButton btnSalvar, btnCancelar;

    public ClientRegister(boolean modal) {
        setModal(modal);
        setTitle("Cadastro de Cliente");
        setSize(420, 380);
        setLayout(null);

        // JDialog deve usar DISPOSE_ON_CLOSE em vez de EXIT_ON_CLOSE
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        init();
    }

    public br.unigran.models.Cliente getDados() {
        br.unigran.models.Cliente c = new br.unigran.models.Cliente();
        c.setNome(txtNome.getText());
        c.setCpf(txtCpf.getText());
        c.setTelefone(txtTelefone.getText());
        c.setEmail(txtEmail.getText());
        c.setEndereco(txtEndereco.getText());
        return c;
    }

    private void init() {
        // 1 - Código
        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(20, 20, 120, 25);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(140, 20, 220, 25);
        add(txtCodigo);

        // 2 - Nome
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 60, 120, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(140, 60, 220, 25);
        add(txtNome);

        // 3 - CPF
        JLabel lblCpf = new JLabel("CPF:");
        lblCpf.setBounds(20, 100, 120, 25);
        add(lblCpf);

        txtCpf = new JTextField();
        txtCpf.setBounds(140, 100, 220, 25);
        add(txtCpf);

        // 4 - Telefone
        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(20, 140, 120, 25);
        add(lblTelefone);

        txtTelefone = new JTextField();
        txtTelefone.setBounds(140, 140, 220, 25);
        add(txtTelefone);

        // 5 - Email
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(20, 180, 120, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(140, 180, 220, 25);
        add(txtEmail);

        // 6 - Endereço
        JLabel lblEndereco = new JLabel("Endereço:");
        lblEndereco.setBounds(20, 220, 120, 25);
        add(lblEndereco);

        txtEndereco = new JTextField();
        txtEndereco.setBounds(140, 220, 220, 25);
        add(txtEndereco);

        // Botões
        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(100, 280, 90, 30);
        add(btnSalvar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(210, 280, 100, 30);
        add(btnCancelar);

    }
    public void addSalvarListener(ActionListener al) { btnSalvar.addActionListener(al); }
    public void addCancelarListener(ActionListener al) { btnCancelar.addActionListener(al); }
}
