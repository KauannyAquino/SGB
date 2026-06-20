import javax.swing.*;
import java.awt.*;

public class TelaBiblioteca extends JFrame {

    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtAno;
    private JLabel lblTotal;

    private JTextArea areaLivros;

    private Biblioteca biblioteca;

    public TelaBiblioteca() {

        biblioteca = new Biblioteca();

        setTitle("Sistema Gerencial de Biblioteca");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(10, 2, 10, 10));

        painel.add(new JLabel("Código"));
        txtCodigo = new JTextField();
        painel.add(txtCodigo);

        painel.add(new JLabel("Título"));
        txtTitulo = new JTextField();
        painel.add(txtTitulo);

        painel.add(new JLabel("Autor"));
        txtAutor = new JTextField();
        painel.add(txtAutor);

        painel.add(new JLabel("Ano"));
        txtAno = new JTextField();
        painel.add(txtAno);

        lblTotal = new JLabel();

        JButton btnCadastrar = new JButton("Cadastrar Livro");
        JButton btnListar = new JButton("Listar Livros");
        JButton btnPesquisar = new JButton("Pesquisar Livro");
        JButton btnRemover = new JButton("Remover Livro");
        JButton btnLimpar = new JButton("Limpar Formulário");

        painel.add(btnCadastrar);
        painel.add(btnListar);
        painel.add(btnPesquisar);
        painel.add(btnRemover);
        painel.add(btnLimpar);

        areaLivros = new JTextArea();

        JScrollPane scroll = new JScrollPane(areaLivros);

        add(painel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnCadastrar.addActionListener(e -> cadastrarLivro());

        btnListar.addActionListener(e -> listarLivros());

        btnPesquisar.addActionListener(e -> pesquisarLivro());

        btnRemover.addActionListener(e -> removerLivro());

        btnLimpar.addActionListener(e -> limparCampos());

    }

    private void cadastrarLivro() {

        int codigo = Integer.parseInt(txtCodigo.getText());
        String titulo = txtTitulo.getText();
        String autor = txtAutor.getText();
        int ano = Integer.parseInt(txtAno.getText());

        Livro livro = new Livro(
                codigo,
                titulo,
                autor,
                ano
        );

        biblioteca.adicionarLivro(livro);

        JOptionPane.showMessageDialog(
                this,
                "Livro cadastrado com sucesso!"
        );

        lblTotal.setText(
                "Total: " +
                        biblioteca.totalLivros() +
                        " livros"
        );

        limparCampos();
    }

    private void listarLivros() {

        areaLivros.setText("");

        areaLivros.append(
                "Livros cadastrados: "
                        + biblioteca.totalLivros()
                        + "\n\n"
        );

        for (Livro livro : biblioteca.getLivros()) {
            areaLivros.append(livro + "\n");
        }
    }

    private void pesquisarLivro() {

        String titulo = JOptionPane.showInputDialog(
                this,
                "Digite o título do livro:"
        );

        if (titulo != null && !titulo.isEmpty()) {

            Livro livro = biblioteca.buscarTitulo(titulo);

            if (livro != null) {

                JOptionPane.showMessageDialog(
                        this,
                        livro.toString(),
                        "Livro encontrado",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Livro não encontrado."
                );
            }
        }
    }

    private void removerLivro() {

        String titulo = JOptionPane.showInputDialog(
                this,
                "Digite o título do livro para remover:"
        );

        if (titulo != null && !titulo.isEmpty()) {

            if (biblioteca.removerLivro(titulo)) {

                lblTotal.setText(
                        "Total: " +
                                biblioteca.totalLivros() +
                                " livros"
                );

                listarLivros();

                JOptionPane.showMessageDialog(
                        this,
                        "Livro removido com sucesso!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Livro não encontrado."
                );
            }
        }
    }

    private void limparCampos() {
        txtCodigo.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
        txtAno.setText("");

        areaLivros.setText("");
    }
}

