package semana02.dia07;

public class Conta {
    int conta;
    private double saldo;
    Cliente titular;

    Conta (int conta, Cliente titular){
        this.conta = conta;
        this.titular = titular;
    }

    void depositar(double valor){
        if (valor <= 0){
            throw new IllegalStateException();
        }
        this.saldo += valor;
    }

    void exibirDados(){
        System.out.printf("Cliente: %s | CPF: %s | Número da conta: %d | Saldo: %.2f%n", this.titular.nome, this.titular.cpf, this.conta, this.saldo);
    }

    double getSaldo(){
        return this.saldo;
    }

    static void main() {
        Cliente cl1 = new Cliente();
        cl1.nome = "josé";
        cl1.cpf = "12345678900";

        Conta c1 = new Conta(101, cl1);
        System.out.println(c1);
    }
}
