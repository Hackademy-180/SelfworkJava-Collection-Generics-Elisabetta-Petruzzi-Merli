import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        
        // prima lista
        List<Student> students = new ArrayList<Student>();

        students.add(new Student("Luca", 25));
        students.add(new Student("Flaminia", 29));
        students.add(new Student("Marco", 30));
        students.add(new Student("Patrizio", 16));

        // seconda lista (vuota)
        List<Student> promossi = new ArrayList<>();

        // ciclo e filtro
        for(Student s : students){

            if(s.getVoto() >=18){
                promossi.add(s);
            }
            
        }

        // stampa lista filtrata
        System.out.println("Studenti promossi:");

        for(Student s : promossi ){
            System.out.println(s.getName() + "- " + s.getVoto());
        }
    }
}
