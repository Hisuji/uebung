import java.util.Arrays;

public class Wetter {
    public static void main(String[] args) {

    int [] temperaturen = {12, 14, 10, 7, 11, 13, 12, 15, 15, 18 ,16 ,13 ,10,12};
    int [] tage = {0,1,2,3,4,5,6,7,8,9,10,11,12,13};

        System.out.println("tag\t"+ "Temperatur");

        for (int i = 0; i < tage.length; i++) {
            System.out.println(tage[i] + "\t" + temperaturen[i]);
        }

        int maxDifferenz = 0;
        int tag1 = 0, tag2 = 0;


        for (int i = 0; i < temperaturen.length - 1; i++) {
            int differenz = Math.abs(temperaturen[i] - temperaturen[i + 1]);


            if (differenz > maxDifferenz) {
                maxDifferenz = differenz;
                tag1 = i;
                tag2 = i + 1;
            }
        }

        System.out.println();
        System.out.println("Die Tage mit dem größten Temperaturunterschied sind:");
        System.out.println("Tag " + tag1 + " und Tag " + tag2 + " mit einem Unterschied von " + maxDifferenz + " Grad.");
    }
}


