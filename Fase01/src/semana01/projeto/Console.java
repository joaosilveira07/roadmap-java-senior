package semana01.projeto;

import java.util.Scanner;

public class Console {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double grausF = 0;
        double grausC = 0;
        int numeroTabuada = 0;
        int n = 0;
        double nota1, nota2 = 0;
        int op = -1;
        do {
            System.out.println("1. Conversor de temperatura (Celsius para Fahrenheints)");
            System.out.println("2. Tabuada");
            System.out.println("3. Par ou ímpar");
            System.out.println("4. Média das notas");
            System.out.println("0. Encerrar");
            System.out.println("Escolha: ");
            op = sc.nextInt();

            switch (op){
                case 0:
                    System.out.println("Encerrando...");
                    break;
                case 1:
                    System.out.println("Digite quantos graus Celsius está: ");
                    grausC = sc.nextDouble();
                    grausF = (grausC * 1.8) + 32;
                    System.out.println("Graus Fahrenheit: " + grausF);
                    break;
                case 2:
                    System.out.println("Digite o número que você quer saber a tabuada: ");
                    numeroTabuada = sc.nextInt();
                    for (int i = 1; i <= 10; i++){
                        System.out.println(numeroTabuada + " * " + i + " = " + numeroTabuada * i);
                    }
                    break;
                case 3:
                    System.out.println("Digite o número: ");
                    n = sc.nextInt();
                    if (n % 2 == 0){
                        System.out.println("O número é par.");
                    } else {
                        System.out.println("O número é ímpar.");
                    }
                    break;
                case 4:
                    System.out.print("Digite a primeira nota: ");
                    nota1 = sc.nextDouble();
                    System.out.print("Digite a segunda nota: ");
                    nota2 = sc.nextDouble();
                    double media = (nota1 + nota2) / 2;
                    System.out.println("Média: " + media);
                    break;
                default:
                    System.out.println("Essa operação é inválida.");
                    break;
            }
        } while (op != 0);
    }
}
