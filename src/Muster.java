import java.util.Scanner;

public class Muster {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int anzahl = scanner.nextInt();

        String muster = ".:|:";

        for(int i = 0; i < anzahl; i++) {
            System.out.print(muster.charAt(i % muster.length()));
        }
    }
}
