package Pr_4;

public class Palindrome {
        public static void main(String[] args) {
            System.out.println(isPalindromeWord(" Казак"));
            System.out.println(isPalindromeWord(" МАДАМ"));
            System.out.println(isPalindromeWord(" А роза упала на лапу Азора"));
            System.out.println(isPalindromeWord(" казак"));
        }
    static boolean isPalindromeWord(String str) {
        // ваш код
        String strnew =str.trim().replace(" ","");
        strnew=strnew.toLowerCase();
        StringBuilder Reversestr = new StringBuilder(strnew);
        Reversestr.reverse();
        return strnew.equals(Reversestr.toString());

    }
}
