package semana01.dia03;

import java.util.Scanner;

public class Desafio03 {
    public static void main(String[] args){
        // slide
        int x = 7;
        if (x > 5){
            System.out.println("A");
        } else if (x > 3){
            System.out.println("B");
        }

        System.out.println(-7 % 2);

        int y = 10;
        if (y > 5 || x / 0 == 1){
            System.out.println("Ok");
        }

        // aquecimento do plano
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        if (n1 > 0){
            System.out.println("Positivo");
        } else if (n1 == 0){
            System.out.println("Zero");
        } else {
            System.out.println("Negativo");
        }

        if (n1 % 2 == 0){
            System.out.println("Par");
        } else {
            System.out.println("Impar");
        }

        // desafio edunio
        int num1, num2, num3;
        num1 = sc.nextInt();
        num2 = sc.nextInt();
        num3 = sc.nextInt();
        double media = (num1 + num2 + num3) / 3.0;
        int maior = num1, menor = num1;

        if (num2 > maior){
            maior = num2;
        }
        if (num3 > maior){
            maior = num3;
        }
        if (num1 > maior) {
            maior = num3;
        }
        System.out.println("Maior: " + maior);
        if (menor > num2) {
            menor = num2;
        }
        if (menor > num3){
            menor = num3;
        }
        if (menor > num1){
            menor = num3;
        }

        sc.close();
    }
}
