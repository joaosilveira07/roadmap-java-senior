package semana02.dia08;

public class ContaPoupanca extends Conta{

    void renderJuros(double taxa){
        saldo += saldo * taxa;
    }
}
