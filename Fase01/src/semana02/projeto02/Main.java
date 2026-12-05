package semana02.projeto02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("==== Biblioteca do bairro ====");
        System.out.println("1. Cadastrar livro físico");
        System.out.println("2. Cadastrar livro digital");
        System.out.println("3. Cadastrar leitor");
        System.out.println("4. Listar livros");
        System.out.println("5. Emprestar livro");
        System.out.println("6. Devolver livro");
        System.out.println("7. Listar empréstimos ativos");
        System.out.println("0. Sair");

        Scanner sc = new Scanner(System.in);
        int op = -1;
        do {
            System.out.println("Escolha uma opção: ");
            op = sc.nextInt();

            switch (op){
                case 1:

                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

                    break;
                case 7:

                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção Inválida, tente novamente!");
                    break;
            }

        } while (op != 0);

        sc.close();
    }
}
