import java.util.ArrayList;
import java.util.List;
public class ListaNombres {
    public static void main(String[] args) {
        List<String> nombres = new ArrayList<>();
        nombres.add("Juan");
        nombres.add("Ana");
        nombres.add("Carlos");
        System.out.println("Nombres: " + nombres);
        nombres.remove("Ana");
        System.out.println("Después de eliminar Ana: " + nombres);
    }
}
