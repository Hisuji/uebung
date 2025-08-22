public class Palindrome {
    public static void main(String[] args) {

        System.out.println(isPalindrom("handnah"));
    }


    public static boolean isPalindrom(String text) {

        text = text.toLowerCase();

        int laenge = text.length();

        for (int i = 0; i < laenge / 2; i++){
            if (text.charAt(i) !=  text.charAt(laenge -1 -i)){
                return false;
            }
        }

        return true;



    }
}
