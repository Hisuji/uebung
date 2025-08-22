import java.util.Scanner;

public class rest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);



        int bedingung = 0;

        // rest wert

        while(bedingung != 3){
            System.out.println(" gebe deine zahl ein");
            int zahl = scanner.nextInt();

            if (zahl % 2 == 0){
                System.out.println("zahl ist grade");
            } else {
                System.out.println("zahl ist ungrade");
            }

            System.out.println("willst du noch einen durchlauf machen? 1: ja 2: nein");
            int ausgabe = scanner.nextInt();
            if( ausgabe == 1){
                bedingung = 1;
            }else if ( ausgabe == 2) {
                bedingung = 3;
            }

        }

    }
}
