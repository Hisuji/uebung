import java.util.Scanner;

public class RautenRechteck {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        System.out.println("gebe die hohe vom rechteck an");
        int hoehe = scanner.nextInt();

        System.out.println("gebe die breite vom rechteck an");
        int breite = scanner.nextInt();


        for (int i = 0; i < hoehe; i++) {

            for (int a = 0; a < breite; a++) {
                System.out.print("#");
            }
            System.out.println();
        }

    }
}
