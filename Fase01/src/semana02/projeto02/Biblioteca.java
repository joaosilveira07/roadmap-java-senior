package semana02.projeto02;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Leitor> leitores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarLivroFisico(int codigo, String nome, String autor, boolean disponivel){
        Livro lf = new LivroFisico(codigo, nome, autor, disponivel);
        livros.add(lf);
        System.out.println("Livro cadastrado com sucesso!");
    }

    public void cadastrarLivroDigital(int codigo, String nome, String autor, int totalLicencas, int licencasEmUso){
        Livro ld = new LivroDigital(codigo, nome, autor, totalLicencas, licencasEmUso);
        livros.add(ld);
        System.out.println("Livro cadastrado com sucesso!");
    }

    public void cadastrarLeitor(int id, String nome){
        Leitor lt = new Leitor(id, nome);
        leitores.add(lt);
        System.out.println("Leitor cadastrado com sucesso!");
    }

    private Livro buscarLivro(int codigo) {
        for (Livro l : livros) {
            if (l.getCodigo() == codigo) {
                return l;
            }
        }
        return null;
    }

    private Leitor buscarLeitor(int id){
        for (Leitor l : leitores){
            if (l.getId() == id){
                return l;
            }
        }
        return null;
    }

    public void listarLivros(){
        for (Livro l : livros){
            System.out.printf("Código: %d | Nome: %s | Autor: %s %n", l.getCodigo(), l.getNome(), l.getAutor());
        }
    }

    public String emprestar(int codigoLivro, int idLeitor, LocalDate hoje){
        Livro lv = buscarLivro(codigoLivro);
        Leitor lt = buscarLeitor(idLeitor);

        if (lv == null){
            return "Livro não encontrado.";
        }

        if (lt == null){
            return "Leitor não encontrado.";
        }

        if (!lt.podePegarMais()){
            return "Leitor não pode pedir empréstimo de mais um livro antes de devolver o que tem.";
        }

        if (!lv.isDisponivel()){
            return "Livro não está disponível para empréstimo";
        }

        if (lt.estaCom(lv)){
            return "Você já tem um empréstimo desse livro.";
        }

        Emprestimo e = new Emprestimo(lv, lt, hoje, hoje.plusDays(lv.calcularPrazo()));
        lv.registrarSaida();
        lt.adicionarEmprestimo(e);
        emprestimos.add(e);

        return "Empréstimo registrado com sucesso!";
    }

    private Emprestimo buscarEmprestimo(Livro livro, Leitor leitor){
        for (Emprestimo e : emprestimos){
            if ( (e.getLivro() == livro) && (e.getLeitor() == leitor) ){
                return e;
            }
        }
        return null;
    }

    public String devolver(int codigoLivro, int idLeitor, LocalDate dataDevolucao){
        Livro lv = buscarLivro(codigoLivro);
        Leitor lt = buscarLeitor(idLeitor);

        if (lv == null){
            return "Livro não encontrado.";
        }

        if (lt == null){
            return "Leitor não encontrado.";
        }

        Emprestimo e = buscarEmprestimo(lv, lt);

        if (e == null){
            return "Não há empréstimo ativo deste livro para este leitor.";
        }

        e.registrarDevolucao(dataDevolucao);
        int diasAtraso = e.calcularDiasDeAtraso();
        int multa = lv.calcularMulta(diasAtraso);
        lv.registrarEntrada();
        lt.removerEmprestimo(e);
        emprestimos.remove(e);
        return "Devolução registrada! Atrasou " + diasAtraso + " dias, multa de: R$ " + multa;
    }
}
