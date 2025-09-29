import java.util.PriorityQueue;

public class priorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> colaPrioridad = new PriorityQueue<>();
        colaPrioridad.add(5);
        colaPrioridad.add(1);
        colaPrioridad.add(3);
        System.out.println(colaPrioridad.poll());
    }
}