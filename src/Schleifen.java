import java.util.Scanner;

public class Schleifen {
    public static void main(String[] args) {



        Scanner scanner = new Scanner(System.in);
        System.out.println(" anzahl der wiederholungen eingeben");

        int anzahlWiederholungen = scanner.nextInt();

        for (int i = 0; i < anzahlWiederholungen; i++ ){
            System.out.println("ich bin ein satz");
        }


    }
}
