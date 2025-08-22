import java.util.Scanner;

public class MusterExtra {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        String wort = scanner.next();

        int laenge = wort.length();
        //char einzelndeBustaben = wort.charAt();


        for (int i = 0; i < wort.length(); i++){
            //System.out.print(wort.charAt(i));
                String muster = ".:" + wort.charAt(i) + ":";
                System.out.print(muster);

        }



        /*for(int i = 0; i < anzahl; i++) {
            System.out.print(muster.charAt(i % muster.length()));
        }*/






    }
}
