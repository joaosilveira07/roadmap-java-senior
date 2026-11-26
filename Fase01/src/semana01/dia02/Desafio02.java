package semana01.dia02;

public class Desafio02 {
    public static void main(String[] args) {
        String nomeProjeto = "Meu Projeto";
        int versaoJdk = 17;
        double memoriaUsadaMb = 512.75;
        double memoriaTotalMb = 2048.0;
        double porcentagem = memoriaUsadaMb / memoriaTotalMb * 100;
        boolean compilouSemErro = true;
        boolean isPar = versaoJdk % 2 == 0;

        System.out.println("Projeto: " + nomeProjeto + "(JDK " + versaoJdk + ")");
        System.out.println("Memória usada: " + porcentagem + "%");
        System.out.println("Versão par? " + isPar);

        // A JVM recebe o bytecode gerado pelo JDK e o traduz para instruções que o seu computador entende, executando o programa.
    }
}
