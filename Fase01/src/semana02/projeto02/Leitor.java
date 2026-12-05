package semana02.projeto02;


import java.util.List;

public class Leitor {
    private final int id;
    private String nome;
    private List<Emprestimo> emprestimosAtivos;

    public Leitor(int id, String nome, List<Emprestimo> emprestimosAtivos){
        this.id = id;
        this.nome = nome;
        this.emprestimosAtivos = emprestimosAtivos;
    }

    public int getId(){
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean estaCom(Livro livro){
        for (){

        }
    }

    public boolean podePegarMais(){
        return emprestimosAtivos.size() < 3;
    }
}
