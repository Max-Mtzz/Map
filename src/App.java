import java.util.HashMap;
import java.util.Map;

public class App {
    public static void main(String[] args) throws Exception {
        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Teclado");
        map.put(2, "Botoncito");
        map.put(3, "Mouse Gamer");
        map.put(1, "Teclado");//ignora duplicados
        map.put(10, "Tele");

        System.out.println(map);//muestra end desorden
        String value = map.get(2);//Obtenemos el valor del objeto 2
        System.out.println(value);

        boolean exist = map.containsKey(10);
        System.out.println("Existe la key 10?: "+exist);

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("La key es: "+entry.getKey()+", el valor es: "+entry.getValue());
        }

        int size = map.size();
        System.out.println("El tamaño es: "+size);
    }
}
