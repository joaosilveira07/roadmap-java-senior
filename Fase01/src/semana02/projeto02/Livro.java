package semana02.projeto02;

public abstract class Livro {
    private final int codigo;
    private final String nome;
    private final String autor;

    public Livro(int codigo, String nome, String autor) {
        this.codigo = codigo;
        this.nome = nome;
        this.autor = autor;
    }

    public abstract int calcularPrazo();

    public abstract int calcularMulta(int dias);

    public abstract boolean isDisponivel();

    public String getNome() {
        return this.nome;
    }

    public String getAutor() {
        return this.autor;
    }

    public int getCodigo(){
        return this.codigo;
    }

    public abstract void registrarSaida();

    public abstract void registrarEntrada();
}

