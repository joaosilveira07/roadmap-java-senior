package semana01.dia04;

import java.util.Random;
import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Random random = new Random();
        int numAleatorio = random.nextInt(100) + 1;
        System.out.println("Número sorteado: " + numAleatorio);
        Scanner sc = new Scanner(System.in);
        int num = -1;
        do {
            System.out.println("Tente acertar o número: ");
            num = sc.nextInt();
            if (num > numAleatorio){
                System.out.println("O seu número é maior que o número sorteado!");
            } else if (num < numAleatorio){
                System.out.println("O seu número é menor que o número sorteado!");
            } else {
                System.out.println("Parabéns!!! Você acertou.");
            }
        } while (num != numAleatorio);
    }
}
