package semana02.projeto02;

public class LivroDigital extends Livro{
    private final int totalLicencas;
    private int licencasEmUso;

    public LivroDigital(int codigo, String nome, String autor, int totalLicencas, int licencasEmUso){
        super(codigo, nome, autor);
        this.totalLicencas = totalLicencas;
        this.licencasEmUso = licencasEmUso;
    }

    @Override
    public int calcularPrazo(){
        return 7;
    }

    @Override
    public int calcularMulta(int dias){
        return 0;
    }

    @Override
    public boolean isDisponivel(){
        return licencasEmUso < totalLicencas;
    }

    @Override
    public void registrarSaida(){
        this.licencasEmUso++;
    }

    @Override
    public void registrarEntrada(){
        this.licencasEmUso--;
    }
}
