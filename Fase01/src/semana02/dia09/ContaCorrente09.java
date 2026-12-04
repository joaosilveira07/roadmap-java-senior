package semana02.dia09;

public class ContaCorrente09 extends Conta09 implements Tributavel{
    @Override
    void sacar(double valor) {
        super.sacar(valor + 1);
    }

    @Override
    int getNumero() {
        return this.numero;
    }

    @Override
    public double calcularImposto() {
        double imposto = saldo * 1.1;

        System.out.printf("Imposto: %.2f%n", imposto);

        return imposto;
    }
}
