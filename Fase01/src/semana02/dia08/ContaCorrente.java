package semana02.dia08;

public class ContaCorrente extends Conta {

    @Override
    void sacar(double valor) {
        super.sacar(valor + 1);
    }
}
