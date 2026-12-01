package semana01.dia04;

import java.util.HashMap;
import java.util.Map;

public class Streams {
    public static void main(String[] args) {
        Map<String, Integer> notas = new HashMap<>();
        notas.put("Ana", 8);
        notas.put("Bruno", 6);
        notas.put("Carla", 9);

        for (Map.Entry<String, Integer> nota : notas.entrySet()){
            double notaFinal = (nota.getValue() * 10.0);
            System.out.println(nota.getKey() + ": " + notaFinal);
        }

        notas.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(nota -> System.out.println(nota.getKey() + ": " + nota.getValue()));

    }
}
