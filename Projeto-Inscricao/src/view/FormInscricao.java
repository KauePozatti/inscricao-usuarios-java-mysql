package view;

import dao.UsuarioDAO;
import modelo.Usuario;
import javax.swing.*;

public class FormInscricao extends JFrame {
    private JTextField txtNome, txtEmail, txtTelefone, txtIdade, txtCidade, txtEstado, txtCurso;
    private JComboBox<String> cbGenero;
    private JButton btnSalvar, btnCancelar;

    public FormInscricao() {
        setTitle("Formulário de Inscrição");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblNome = new JLabel("Nome Completo:");
        lblNome.setBounds(20, 20, 120, 20);
        add(lblNome);
        txtNome = new JTextField();
        txtNome.setBounds(150, 20, 200, 20);
        add(txtNome);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(20, 50, 120, 20);
        add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(150, 50, 200, 20);
        add(txtEmail);

        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(20, 80, 120, 20);
        add(lblTelefone);
        txtTelefone = new JTextField();
        txtTelefone.setBounds(150, 80, 200, 20);
        add(txtTelefone);

        JLabel lblIdade = new JLabel("Idade:");
        lblIdade.setBounds(20, 110, 120, 20);
        add(lblIdade);
        txtIdade = new JTextField();
        txtIdade.setBounds(150, 110, 200, 20);
        add(txtIdade);

        JLabel lblGenero = new JLabel("Gênero:");
        lblGenero.setBounds(20, 140, 120, 20);
        add(lblGenero);
        cbGenero = new JComboBox<>(new String[]{"Masculino", "Feminino", "Outro"});
        cbGenero.setBounds(150, 140, 200, 20);
        add(cbGenero);

        JLabel lblCidade = new JLabel("Cidade:");
        lblCidade.setBounds(20, 170, 120, 20);
        add(lblCidade);
        txtCidade = new JTextField();
        txtCidade.setBounds(150, 170, 200, 20);
        add(txtCidade);

        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(20, 200, 120, 20);
        add(lblEstado);
        txtEstado = new JTextField();
        txtEstado.setBounds(150, 200, 200, 20);
        add(txtEstado);

        JLabel lblCurso = new JLabel("Curso de Interesse:");
        lblCurso.setBounds(20, 230, 120, 20);
        add(lblCurso);
        txtCurso = new JTextField();
        txtCurso.setBounds(150, 230, 200, 20);
        add(txtCurso);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(80, 280, 100, 30);
        add(btnSalvar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(200, 280, 100, 30);
        add(btnCancelar);

        btnSalvar.addActionListener(e -> salvarUsuario());

        setVisible(true);
    }

    private void salvarUsuario() {
        Usuario u = new Usuario();
        u.setNomeCompleto(txtNome.getText());
        u.setEmail(txtEmail.getText());
        u.setTelefone(txtTelefone.getText());
        u.setIdade(Integer.parseInt(txtIdade.getText()));
        u.setGenero(cbGenero.getSelectedItem().toString());
        u.setCidade(txtCidade.getText());
        u.setEstado(txtEstado.getText());
        u.setCursoInteresse(txtCurso.getText());

        UsuarioDAO dao = new UsuarioDAO();
        dao.salvar(u);

        JOptionPane.showMessageDialog(this, "Usuário salvo com sucesso!");
    }

    public static void main(String[] args) {
        new FormInscricao();
    }
}
