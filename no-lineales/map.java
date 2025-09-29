import java.util.HashMap;
import java.util.Map;

public class map {
    public static void main(String[] args) {
        Map<String, Integer> edades = new HashMap<>();
        edades.put("Ana", 20);
        edades.put("Luis", 25);
        System.out.println(edades.get("Ana"));
    }
}