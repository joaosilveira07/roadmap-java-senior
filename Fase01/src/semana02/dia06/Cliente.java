package semana02.dia06;

public class Cliente {
    String nome;
    String cpf;

    static void main() {
        Cliente c1 = new Cliente();
        c1.nome = "José";
        c1.cpf = "12345678900";
        System.out.printf("Cliente 1: %s | CPF: %s%n", c1.nome, c1.cpf);
        Cliente c2 = new Cliente();
        c2.nome = "Maria";
        c2.cpf = "98765432100";
        System.out.printf("Cliente 2: %s | CPF: %s%n", c2.nome, c2.cpf);
    }
}
