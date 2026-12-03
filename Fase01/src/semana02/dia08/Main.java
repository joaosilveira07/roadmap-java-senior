package semana02.dia08;

public class Main {
    static void main() {
        Conta[] contas = {new ContaCorrente(), new ContaPoupanca()};
        for (Conta c : contas){
            c.depositar(100);
            c.sacar(10);
        }
    }
}
