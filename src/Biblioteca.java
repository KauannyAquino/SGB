import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Livro> livros;

    public Biblioteca() {
        livros = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public Livro buscarTitulo(String titulo) {

        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public boolean removerLivro(String titulo) {

        Livro livro = buscarTitulo(titulo);

        if (livro != null) {
            livros.remove(livro);
            return true;
        }
        return false;
    }

    public int totalLivros() {
        return livros.size();
    }
}