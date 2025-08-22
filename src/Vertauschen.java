public class Vertauschen {
    public static void main(String[] args) {

        int[] zahlen = {1, 2, 3, 4, 5};
        int[] neuezahlen = new int[zahlen.length];

        for (int i = 0; i < zahlen.length; i++) {
            if (i+1 == zahlen.length) { // auf den selben nenner bringen wie lenght gezählt wird
                neuezahlen[i] = zahlen[0];
                break;
            }
            neuezahlen[i] = zahlen[i+1];
        }

        for (int i = 0; i < neuezahlen.length; i++) {
            System.out.println(neuezahlen[i]);
        }
    }
}
