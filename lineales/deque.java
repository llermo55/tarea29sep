import java.util.Deque;
import java.util.LinkedList;

public class deque {
    public static void main(String[] args) {
        Deque<String> deque = new LinkedList<>();
        deque.addFirst("Inicio");
        deque.addLast("Fin");
        System.out.println(deque);
    }
}
