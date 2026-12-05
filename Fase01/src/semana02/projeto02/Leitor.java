package semana02.projeto02;

public class Leitor {
    private String nome;
    private int idade;

    public Leitor(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}
