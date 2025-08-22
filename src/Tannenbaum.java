import java.util.Scanner;

public class Tannenbaum {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Tannenbaum Kronen hohe: ");
        int kronenHohe = scanner.nextInt();

        int stemHeight = kronenHohe / 3;
        int stemWidth = (kronenHohe / 3) * 2 + 1;

        System.out.println("Kronenhohe: " + kronenHohe);

        printCrown(kronenHohe);
        printStem(stemHeight,stemWidth);
    }

    public static void printCrown(int height) {

        for (int i = 1; i <= height;i++){

            int muster = 2 * i - 1;
            int space = height - i;

            for (int j = 0; j < space; j++){
                System.out.print(" ");
            }
            for (int j = 0; j < muster; j++){
                System.out.print("#");
            }
            System.out.println();
        }


    }
    public static void printStem(int height, int width) {

        for (int i = 0; i < height; i++) {

            int space = (width - 1) / 2 + 2;


            for (int j = 0; j < space; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < width; j++) {
                System.out.print("#");
            }
            System.out.println();

        }
    }
}
