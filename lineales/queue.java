import java.util.LinkedList;
import java.util.Queue;

public class queue {
    public static void main(String[] args) {
        Queue<String> cola = new LinkedList<>();
        cola.add("Juan");
        cola.add("Ana");
        cola.add("Luis");
        System.out.println(cola.poll());
    }
}