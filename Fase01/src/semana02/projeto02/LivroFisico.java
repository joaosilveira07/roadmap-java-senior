package semana02.projeto02;

public class LivroFisico extends Livro{
    private boolean disponivel;

    public LivroFisico(int codigo, String nome, String autor, boolean disponivel) {
        super(codigo, nome, autor);
        this.disponivel = disponivel;
    }

    @Override
    public int calcularPrazo(){
        return 14;
    }

    @Override
    public int calcularMulta(int diasAtraso) {
        return diasAtraso;
    }

    @Override
    public boolean isDisponivel(){
        return disponivel;
    }

    @Override
    public void registrarSaida(){
        this.disponivel = false;
    }

    @Override
    public void registrarEntrada(){
        this.disponivel = true;
    }
}
