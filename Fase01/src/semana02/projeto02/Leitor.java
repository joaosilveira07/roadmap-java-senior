package semana02.projeto02;


import java.util.ArrayList;
import java.util.List;

public class Leitor {
    private final int id;
    private final String nome;
    private List<Emprestimo> emprestimosAtivos = new ArrayList<>();

    public Leitor(int id, String nome){
        this.id = id;
        this.nome = nome;
    }

    public int getId(){
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean estaCom(Livro livro){
        for (Emprestimo e : emprestimosAtivos){
            if (e.getLivro() == livro){
                return true;
            }
        }
        return false;
    }

    public boolean podePegarMais(){
        return emprestimosAtivos.size() < 3;
    }

    public void adicionarEmprestimo (Emprestimo e){
        emprestimosAtivos.add(e);
    }

    public void removerEmprestimo (Emprestimo e){
        emprestimosAtivos.remove(e);
    }
}
