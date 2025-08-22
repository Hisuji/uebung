import java.util.Arrays;
import java.util.Scanner;

public class WerteBerechner {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("wie viele zahlen möchtest du eingeben");
        int laenge = scanner.nextInt();

        double[] numbers = new double[laenge];

        for (int i = 0; i < laenge; i++) {
            System.out.println("zahl " + (i + 1) + ": ");
            numbers[i] = scanner.nextDouble();
        }

        System.out.println(Arrays.toString(numbers));


        minimum(numbers);
        maximum(numbers);
        mittelwert(numbers);

    }

    public static double minimum(double[] numbers) {
        double min = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        System.out.println("Minumum ist: " + min);
        return min;
    }

    public static double maximum(double[] numbers) {
        double max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Maximum ist: " + max);
        return max;
    }

    public static double mittelwert(double[] numbers) {
        double sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        double mittelwert = sum / numbers.length;

        System.out.println("Der Mittelwert ist: " + mittelwert);

        return mittelwert;
    }
}

