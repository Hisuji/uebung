import java.util.Random;
import java.util.Scanner;

public class Raten {
    public static void main(String[] args) {

        Random random = new Random();
        int counter = 1;

        int zufallszahl = random.nextInt(100 + 1);



        while (counter <= 3){
            System.out.println(zufallszahl);

            Scanner scanner = new Scanner(System.in);

            int zahlenEingabe = scanner.nextInt();

            if(zufallszahl == zahlenEingabe){
                System.out.println("du hast die richtige zahl eingegeben");
                counter = 3;
            } else if (zufallszahl < zahlenEingabe) {
                System.out.println("die gesuchte zahl ist kleiner");
                counter++;
            } else {
                System.out.println("die gesuchte zahl ist größer");
                counter++;
            }
        }




    }
}
