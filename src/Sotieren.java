import java.util.Arrays;

public class Sotieren {
    public static void main(String[] args) {

        int[] myNumbers = {9, 3, 2, 8, 6, 7, 5, 4, 1};

        System.out.print("sotiertes array: ");
        Arrays.sort(myNumbers);
        System.out.println(Arrays.toString(myNumbers));
    }
}

