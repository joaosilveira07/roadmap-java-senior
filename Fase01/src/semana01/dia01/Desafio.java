package semana01.dia01;

public class Desafio {
    public static void main(String[] args){
        int[] notas = {};
        int soma = 0;
        double media;
        for (int nota : notas){
            soma += nota;
        }
        media = (double) soma / notas.length;
        System.out.println("Media: " + media);
        if (media >= 6){
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }

        // o javac gera o arquivo Desafio.class, a JVM executa o Desafio.class
    }
}
