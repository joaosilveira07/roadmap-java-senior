package semana03.dia11;

public class Conta {
    double saldo;

    public double depositar(double valor){
        return saldo += valor;
    }

    public double depositar(double valor, String descricao){
        saldo += valor;
        System.out.println(descricao);
        return saldo;
    }
}
