
package br.com.formulariojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.awt.*;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class FormularioFrame extends JFrame {

    private static final Path CAMINHO_ARQUIVO =
            Paths.get("formulario.json");

    private final JTextField txtNome = new JTextField();
    private final JTextField txtEmail = new JTextField();
    private final JTextField txtTelefone = new JTextField();
    private final JTextField txtCurso = new JTextField();

    private final JComboBox<String> cbTurno =
            new JComboBox<>(new String[]{
                "-Selecione-", "Manhã", "Tarde",
                "Noite", "Integral"
            });

    private final JTextArea areaObservacoes =
            new JTextArea(4, 20);

    private final JButton btnLimpar =
            new JButton("Limpar");

    private final JButton btnGravar =
            new JButton("Gravar");

    private final JLabel lblStatus = new JLabel(" ");

    public FormularioFrame() {

        setTitle("Formulário de Contato");
        setSize(550, 650);
        setMinimumSize(new Dimension(500, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        criarInterface();

        btnGravar.addActionListener(e -> salvarRegistro());
        btnLimpar.addActionListener(e -> limparCampos());
    }

    private void criarInterface() {

        JPanel principal = new JPanel(new BorderLayout(15, 15));
        principal.setBorder(new EmptyBorder(25, 30, 25, 30));
        principal.setBackground(new Color(245, 247, 250));

        JLabel titulo = new JLabel(
                "FORMULÁRIO DE CONTATO",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(new Color(35, 65, 110));

        principal.add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(
                new GridLayout(0, 1, 8, 8)
        );

        formulario.setBackground(new Color(245, 247, 250));

        adicionarCampo(formulario, "Nome (obrigatório):", txtNome);
        adicionarCampo(formulario, "E-mail (obrigatório):", txtEmail);
        adicionarCampo(formulario, "Telefone:", txtTelefone);
        adicionarCampo(formulario, "Curso:", txtCurso);
        adicionarCampo(formulario, "Turno:", cbTurno);

        JLabel lblObservacoes = new JLabel("Observações:");
        lblObservacoes.setFont(new Font("Arial", Font.BOLD, 13));

        areaObservacoes.setLineWrap(true);
        areaObservacoes.setWrapStyleWord(true);
        areaObservacoes.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(areaObservacoes);
        scroll.setPreferredSize(new Dimension(450, 90));

        JPanel painelObs = new JPanel(new BorderLayout(5, 5));
        painelObs.setBackground(new Color(245, 247, 250));
        painelObs.add(lblObservacoes, BorderLayout.NORTH);
        painelObs.add(scroll, BorderLayout.CENTER);

        formulario.add(painelObs);

        principal.add(formulario, BorderLayout.CENTER);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));

        botoes.setBackground(new Color(245, 247, 250));

        btnLimpar.setPreferredSize(new Dimension(130, 40));
        btnGravar.setPreferredSize(new Dimension(130, 40));

        btnLimpar.setBackground(new Color(180, 190, 205));
        btnGravar.setBackground(new Color(35, 100, 180));

        btnLimpar.setForeground(Color.BLACK);
        btnGravar.setForeground(Color.WHITE);

        btnGravar.setFocusPainted(false);
        btnLimpar.setFocusPainted(false);

        botoes.add(btnLimpar);
        botoes.add(btnGravar);

        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setBackground(new Color(245, 247, 250));
        lblStatus.setForeground(new Color(45, 95, 65));
        rodape.add(lblStatus, BorderLayout.CENTER);
        rodape.add(botoes, BorderLayout.SOUTH);
        principal.add(rodape, BorderLayout.SOUTH);

        setContentPane(principal);
    }

    private void adicionarCampo(
            JPanel painel, String texto, JComponent campo) {

        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 13));

        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(450, 32));

        JPanel linha = new JPanel(new BorderLayout(5, 5));
        linha.setBackground(new Color(245, 247, 250));

        linha.add(label, BorderLayout.NORTH);
        linha.add(campo, BorderLayout.CENTER);

        painel.add(linha);
    }

    private void salvarRegistro() {

        if (!validarCampos()) {
            return;
        }

        RegistroFormulario registro = new RegistroFormulario(
                txtNome.getText().trim(),
                txtEmail.getText().trim(),
                txtTelefone.getText().trim(),
                txtCurso.getText().trim(),
                cbTurno.getSelectedItem().toString(),
                areaObservacoes.getText().trim()
        );

        try {

            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .create();

            List<RegistroFormulario> registros =
                    new ArrayList<>();

            if (Files.exists(CAMINHO_ARQUIVO)) {

                try (Reader reader = Files.newBufferedReader(
                        CAMINHO_ARQUIVO,
                        StandardCharsets.UTF_8)) {

                    List<RegistroFormulario> existentes =
                            gson.fromJson(
                                    reader,
                                    new TypeToken<List<RegistroFormulario>>() {
                                    }.getType()
                            );

                    if (existentes != null) {
                        registros.addAll(existentes);
                    }
                }
            }

            registros.add(registro);

            try (Writer writer = Files.newBufferedWriter(
                    CAMINHO_ARQUIVO,
                    StandardCharsets.UTF_8)) {

                gson.toJson(registros, writer);
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Registro salvo com sucesso!\n\nArquivo: "
                    + CAMINHO_ARQUIVO.toAbsolutePath(),
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limparCampos();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar o arquivo JSON:\n"
                    + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private boolean validarCampos() {

        String nome = txtNome.getText().trim();
        String email = txtEmail.getText().trim();
        String telefone = txtTelefone.getText().trim();

        if (nome.isEmpty()) {
            mostrarErro("Informe o nome.", txtNome);
            return false;
        }

        if (email.isEmpty()) {
            mostrarErro("Informe o e-mail.", txtEmail);
            return false;
        }

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            mostrarErro("Informe um e-mail válido.", txtEmail);
            return false;
        }

        if (!telefone.isEmpty()
                && !telefone.replaceAll("\\D", "").matches("\\d{10,11}")) {
            mostrarErro("Informe um telefone com DDD (10 ou 11 dígitos).", txtTelefone);
            return false;
        }

        if (cbTurno.getSelectedIndex() == 0) {
            mostrarErro("Selecione um turno.", cbTurno);
            cbTurno.requestFocus();
            return false;
        }

        lblStatus.setText(" ");
        return true;
    }

    private void mostrarErro(String mensagem, JComponent campo) {
        lblStatus.setForeground(new Color(170, 45, 45));
        lblStatus.setText(mensagem);
        campo.requestFocusInWindow();
    }

    private void limparCampos() {

        txtNome.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
        txtCurso.setText("");

        cbTurno.setSelectedIndex(0);

        areaObservacoes.setText("");
        lblStatus.setText(" ");

        txtNome.requestFocus();
    }

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception ex) {
            System.err.println(
                    "Não foi possível alterar o tema visual."
            );
        }

        SwingUtilities.invokeLater(() -> {
            new FormularioFrame().setVisible(true);
        });
    }
}

