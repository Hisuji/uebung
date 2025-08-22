import java.util.Scanner;

public class Wortketten {
    public static void main(String[] args) {

        int punkteSpieler1 = 0;
        int punkteSpieler2 = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("gibt ein anfangswort ein: ");

        String eingabe = scanner.next();

        System.out.println(eingabe);

        int laenge = eingabe.length();
        //System.out.println(eingabe.charAt(laenge -1)); // letzte

        //System.out.println(eingabe.charAt(0)); // erste

        char letzterBustabe = eingabe.charAt(laenge -1);

        boolean stop = false;

        while (!stop){

            System.out.println();
            System.out.println("spieler 1. gebe dein wort ein");

            String eingabeSpieler1 = scanner.next();


           char ersterBustabespielereingabe = eingabeSpieler1.charAt(0);
           int punktevergabe = eingabeSpieler1.length();

            if (letzterBustabe == ersterBustabespielereingabe){
                punkteSpieler1  += punktevergabe ;
                System.out.println("spieler 1 aktuelle punkte: " +punkteSpieler1);
                System.out.println();

                if (punkteSpieler1 >= 30){
                    stop = true;
                }

            } else{
                punkteSpieler1 = 0;
                punkteSpieler2 = 30;
                System.out.println();
                System.out.println("spieler 2 hat gewonnen da spieler 1 ein wort geschrieben hat was nicht den selben anfangsbustaben hat");

            }

            System.out.println("spieler 2. gebe dein wort ein");
            char letzterbustabespieler1 = eingabeSpieler1.charAt(eingabeSpieler1.length()-1);
            String eingabeSpieler2 = scanner.next();
            char ersterBustabespieler2eingabe = eingabeSpieler2.charAt(0);

            if (ersterBustabespieler2eingabe == letzterbustabespieler1){
                int punkteverteilung2 = eingabeSpieler2.length();
                punkteSpieler2 +=  punkteverteilung2;
                System.out.println();
                System.out.println("spieler 2 aktuelle punkte: " + punkteSpieler2);

                if (punkteSpieler2 >= 30){
                    stop = true;
                }


            } else {
                punkteSpieler1 = 30;
                punkteSpieler2 = 0;
                System.out.println();
                System.out.println("spieler 1 hat gewonnen da spieler 2 ein wort geschrieben hat was nicht den selben anfangsbustaben hat");
            }

        }

        if (punkteSpieler1 > punkteSpieler2){
            System.out.println("spieler 1 hat gewonnen");
        } else if (punkteSpieler2 > punkteSpieler1) {
            System.out.println("spieler 2 hat gewonnen");
        } else {
            System.out.println("unendschieden");
        }
    }
}
