import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestPersona{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        List<Persona> persone = new ArrayList<Persona>();

        persone.add(new Persona("Lucia", 29));
        persone.add(new Persona("Benedetta ", 30));
        persone.add(new Persona("Giulio", 18));

        // stampare lista con indice
        System.out.println("Lista persone:");
        for (int i = 0; i< persone.size(); i++){
            System.out.println(i + " " + persone.get(i).getNome() + " " + persone.get(i).getAge());
        }

        // chiedere quale persona si vuole modificare
        System.out.println("Inserisci indice della persona da modificare:");
        int indice = input.nextInt();
        input.nextLine();               //pulisce buffer

        // chiedere nuovi dati
        System.out.println("Nuovo nome:");
        String nuovoNome = input.nextLine();
        
        System.out.println("Nuova età");
        int nuovoAge = input.nextInt();

        // aggiornare l'oggetto
        persone.get(indice).setNome(nuovoNome);
        persone.get(indice).setAge(nuovoAge);

        // stamp lista aggiornata
        System.out.println("Lista aggiornata");
        for(Persona p : persone){
            System.out.println(p.getNome() + " " + p.getAge());
        }

        input.close();


    }
}