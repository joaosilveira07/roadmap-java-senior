package semana01.dia03;

import java.util.*;

public class Collections {
    public static void main(String[] args){
        List<Integer> notas = new ArrayList<>(Arrays.asList(7, 5, 9, 7, 10, 5));
        Set<Integer> notasUnicas = new HashSet<>(notas);
        Map<String, Integer> contagem = new HashMap<>();
        contagem.put("total", notas.size());
        contagem.put("unicas", notasUnicas.size());

        double media = 0;
        for (int nota : notas){
            media += nota;
        }
        media = media / (double) notas.size();
        System.out.println("Lista: " + notas);
        System.out.println("Set: " + notasUnicas);
        System.out.println("Map: " + contagem);
        System.out.println("Media: " + media);

        // set tem menos elementos que a list, pois o set não aceita elementos repetidos.
    }
}
