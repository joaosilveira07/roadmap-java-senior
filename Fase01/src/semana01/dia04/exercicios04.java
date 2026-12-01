package semana01.dia04;

import java.util.Scanner;

public class exercicios04 {
    static int fatorial(int n){
        int acumulador = 1;
        for (int i = n; i >= 1; i--){
            acumulador *= i;
        }
        return acumulador;
    }

    public static void main(String[] args){
        // aquecer
        Scanner sc = new Scanner(System.in);
//        int numeroLido = sc.nextInt();
//        for (int i = 1; i <= 10; i++){
//            System.out.println(numeroLido + " x " + i + " = " + numeroLido * i);
//        }

        // praticar
        System.out.println("Digite um número pro fatorial: ");
        int n = sc.nextInt();
        System.out.println("número antes do fatorial: " + n);
        int nFatorial = fatorial(n);
        System.out.println("número fatorial: " + nFatorial);

    }
}
