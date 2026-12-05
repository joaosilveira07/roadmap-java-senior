package semana02.projeto02;


public class Leitor {
    private final int id;
    private String nome;
    private int emprestimosAtivos;

    public Leitor(int id, String nome, int emprestimosAtivos){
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

    public int getEmprestimosAtivos(){
        return emprestimosAtivos;
    }

    public boolean limiteDeEmprestimo(){
        return emprestimosAtivos < 3;
    }
}
