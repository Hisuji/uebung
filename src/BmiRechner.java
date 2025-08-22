import java.util.Scanner;

public class BmiRechner {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println(" geben sie ihr gewicht an (in Kg)");

        double gewichtInKg = scanner.nextDouble();

        System.out.println(" geben sie ihr gewicht an (in meter)");

        double groesseInM = scanner.nextDouble();

        double bmi = gewichtInKg / (groesseInM * groesseInM);


        if (bmi < 20){
            System.out.println("BMI: " + bmi + " " + "Untergewicht");
        }else if (bmi >= 20 && bmi <= 25){
            System.out.println("BMI: " + bmi + " " + "Normalgewicht");
        } else if (bmi >= 25 && bmi <= 30) {
            System.out.println("BMI: " + bmi + " " + "übergewicht");
        } else if (bmi >=30 && bmi <= 40) {
            System.out.println("BMI: " + bmi + " " + "starkes übergewicht");
        } else {
            System.out.println("BMI: " + bmi + " " + "Extremes übergewicht");
        }


    }
}
