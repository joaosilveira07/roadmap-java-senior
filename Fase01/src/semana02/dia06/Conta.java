package semana02.dia06;

public class Conta {
    int numero;
    double saldo;
    Cliente titular;

    void exibirDados(){
        System.out.printf("Cliente: %s | CPF: %s | Número da conta: %d | Saldo: %.2f%n", this.titular.nome, this.titular.cpf, this.numero, this.saldo);
    }

    static void main() {
        Conta c1 = new Conta();
        c1.numero = 101;
        c1.saldo = 599.99;

        Cliente cl1 = new Cliente();
        cl1.nome = "José";
        cl1.cpf = "12345678900";

        c1.titular = cl1;
        c1.exibirDados();
    }
}
