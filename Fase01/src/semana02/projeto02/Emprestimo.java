package semana02.projeto02;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Livro livro;
    private Leitor leitor;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, Leitor leitor, LocalDate dataEmprestimo, LocalDate dataPrevistaDevolucao) {
        this.livro = livro;
        this.leitor = leitor;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public void registrarDevolucao(LocalDate data){
        this.dataDevolucao = data;
    }

    public int calcularDiasDeAtraso(){
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataDevolucao);
        if (diasAtraso <= 0){
            return 0;
        }
        return (int) diasAtraso;
    }

    public Livro getLivro(){
        return this.livro;
    }

    public Leitor getLeitor(){
        return this.leitor;
    }
}
