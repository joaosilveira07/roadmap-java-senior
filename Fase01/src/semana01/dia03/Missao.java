package semana01.dia03;

import java.util.Scanner;

public class Missao {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("digite primeiro numero: ");
        int n1 = sc.nextInt();

        System.out.println("digite segundo numero: ");
        int n2 = sc.nextInt();

        System.out.println("digite 1 para adição, 2 para subtração, 3 para multiplicação e 4 para divisão: ");
        int op = sc.nextInt();

        switch (op){
            case 1:
                System.out.println(n1 + n2);
                break;
            case 2:
                System.out.println(n1 - n2);
                break;
            case 3:
                System.out.println(n1 * n2);
                break;
            case 4:
                if (n2 == 0){
                    System.out.println("não é possível dividir por 0.");
                    break;
                } else {
                    System.out.println((double) n1 / n2);
                    break;
                }
            default:
                System.out.println("Operação inválida.");
                break;
        }
    }
}
