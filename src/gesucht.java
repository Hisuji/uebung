import java.util.Scanner;

public class gesucht {
    public static void main(String[] args) {
        boolean suche = false;
        Scanner scanner = new Scanner(System.in);

        System.out.println("größe vom array eingeben");
        int arrayLaenge = scanner.nextInt();

        int[] array = new int[arrayLaenge];

        System.out.println(" gebe die elemente ein die im array sein sollen");

        for (int i = 0; i < arrayLaenge; i++){
            System.out.println("welche zahl soll ins array ?: " + "zahl:" + i );
            array[i] = scanner.nextInt();
            System.out.println();


        }

        while(!suche){
            System.out.println("welche zahl möchtest du suchen? ");
            int gesuchteZahl = scanner.nextInt();

            for (int i = 0; i < arrayLaenge; i++){

                if (gesuchteZahl == array[i]) {
                    System.out.println(" die gesuchte zahl: " + gesuchteZahl + " ist im array vorhanden");
                    suche = true;
                } else {
                    System.out.println(" die gesuchte zahl: " + gesuchteZahl + " ist nicht vorhanden ");
                }

            }
        }
    }
}
