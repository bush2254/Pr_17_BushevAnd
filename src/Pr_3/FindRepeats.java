package Pr_3;

public class FindRepeats {
    public static void main(String[] args) {
        System.out.println(numberOfRepeats("раз, два, три, раз, раз", "раз"));
    }


    static int numberOfRepeats(String text, String substring) {
        int count = 0;
        // код метода
        StringBuilder sb = new StringBuilder(text);

        while (sb.indexOf(substring) != -1){
            count+=1;
            sb.delete(sb.indexOf(substring), sb.indexOf(substring) + substring.length() + 1);

        }
        return count;
    }

}
