import java.util.Hashtable;

public class hashTable {
    public static void main(String[] args) {
        Hashtable<String, String> tabla = new Hashtable<>();
        tabla.put("Usuario1", "Ana");
        tabla.put("Usuario2", "Luis");
        System.out.println(tabla.get("Usuario1"));
    }
}