package semana02.projeto02;

import java.time.LocalDate;

public class Biblioteca {
    public Livro cadastrarLivroFisico(int codigo, String nome, String autor, boolean disponivel){
        return new LivroFisico(codigo, nome, autor, disponivel);
    }

    public Livro cadastrarLivroDigital(int codigo, String nome, String autor, int totalLicencas, int licencasEmUso){
        return new LivroDigital(codigo, nome, autor, totalLicencas, licencasEmUso);
    }

    public Leitor cadastrarLeito(int id, String nome, int emprestimosAtivos){
        return new Leitor(id, nome, emprestimosAtivos);
    }

    public void listarLivros(){
        for (Livro l : listaLivros){
            System.out.printf("Código: %d | Nome: %s | Autor: %s %n");
        }
    }

    public String emprestar(Livro livro, Leitor leitor, int codigo, int idLeitor, LocalDate hoje){
        if (!(livro.getCodigo() == codigo)){
            return "Livro não encontrado.";
        }
        if (!(leitor.getId() == idLeitor)){
            return "Leitor não encontrado";
        }
        if (!livro.isDisponivel()){
            return "Livro não está disponível para empréstimo";
        }
        if (!leitor.limiteDeEmprestimo()){
            return "Leitor não pode pedir empréstimo de mais um livro antes de devolver o que tem.";
        }
        if ()

    }
}
