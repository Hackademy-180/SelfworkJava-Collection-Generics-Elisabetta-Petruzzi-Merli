import java.util.ArrayList;
import java.util.List;

public class SenzaDuplicati {
    public static void main(String[] args) {
        
        List<String> lista = new ArrayList<>();

        lista.add("Mario");
        lista.add("Mario");
        lista.add("Mario");
        lista.add("Cristiano");
        lista.add("Francesco");
        lista.add("Emanuele");

        System.out.println("Lista originale ");
        System.out.println(lista);

        // lista senza duplicati
        List<String> senzaDuplicati = new ArrayList<>();

        for (String elemento : lista){
            if(!senzaDuplicati.contains(elemento)){
                senzaDuplicati.add(elemento);
            }
        }

        System.out.println("Lista senza duplicati");
        System.out.println(senzaDuplicati);

    }
}
