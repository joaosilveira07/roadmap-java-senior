package semana02.projeto02;

public abstract class Livro {
    private final String nome;
    private final String autor;
    private final int numPaginas;

    public Livro(String nome, String autor, int numPaginas) {
        this.nome = nome;
        this.autor = autor;
        this.numPaginas = numPaginas;
    }

    public String getNome() {
        return this.nome;
    }

    public String getAutor() {
        return this.autor;
    }

    public int getNumPaginas() {
        return this.numPaginas;
    }
}

