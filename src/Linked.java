import java.util.LinkedHashMap;
import java.util.Map;

public class Linked {
    public static void main(String[] args) throws Exception {
        Map<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Teclado");
        map.put(2, "Botoncito");
        map.put(3, "Mouse Gamer");
        map.put(1, "Teclado");
        map.put(10, "Tele");

        System.out.println(map);//Muestra en el orden de llegada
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
