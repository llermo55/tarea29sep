import java.util.*;

public class graph {
    public static void main(String[] args) {
        Map<String, List<String>> grafo = new HashMap<>();
        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D"));
        grafo.put("C", Arrays.asList("A"));
        System.out.println(grafo);
    }
}