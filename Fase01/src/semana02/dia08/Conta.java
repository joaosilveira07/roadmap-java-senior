package semana02.dia08;

public class Conta {
    private int numero;
    protected double saldo;

    void depositar(double valor){
        if (valor <= 0){
            throw new IllegalStateException();
        }
        this.saldo += valor;
    }

    void sacar(double valor){
        if (valor > saldo){
            throw new IllegalStateException();
        }
        this.saldo -= valor;
        System.out.println("Sacou " + valor + " | saldo: " + saldo);
    }
}
