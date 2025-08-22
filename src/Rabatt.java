import java.util.Scanner;

public class Rabatt {

    int menge;
    double preis;
    double kg;

    Rabatt( int menge, double preis, double kg){
        this.menge = menge;
        this.preis = preis;
        this.kg = kg;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("wie viele prokute hat der kunde? ( ganze zahlen angeben)");
        int mengeEingabe = scanner.nextInt();
        System.out.println("was kostet ein produkt?");
        double preisEingabe = scanner.nextDouble();
        System.out.println("wie viel wiegt das produkt?");
        double gewichtEingabe = scanner.nextDouble();


        Rabatt bestellung1 = new Rabatt(mengeEingabe, preisEingabe, gewichtEingabe);

        double gesammtpreis = bestellung1.menge * bestellung1.preis;
        double gerundet = Math.round((gesammtpreis*100 / 100));
        double gesammtgewicht = bestellung1.kg * bestellung1.menge;

        double rabatt10 = (gerundet - ((gerundet / 100) * 10));
        double rabatt20 = (gerundet - ((gerundet / 100) * 20));

        double differenzRabatt10 = gerundet - rabatt10;
        double differenzRabatt20 = gerundet - rabatt20;

        double differenzRabatt10Gerundet = Math.round((gesammtpreis*100 / 100));
        double differenzRabatt20Gerundet = Math.round((gesammtpreis*100 / 100));


        if(gesammtgewicht >= 50){
            System.out.println( "Kunde bekommt 20% rabatt " + "preis ohne rabatt: " + gerundet + " preis mit rabatt " + rabatt20 + " sie spaaren: " + differenzRabatt20Gerundet);
        } else if (gesammtgewicht >= 10) {
            System.out.println(" kunde bekommt 10% rabatt " + "preis ohne rabatt: " + gerundet + " preis mit rabatt " + rabatt10 + " sie spaaren: " + differenzRabatt10Gerundet);
        } else {
            System.out.println( "Kunde bekommt keinen rabatt " + "Gesammt preis: " + gerundet);
        }






    }
}

