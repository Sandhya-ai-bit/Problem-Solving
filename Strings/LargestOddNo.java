
package Strings;

public class LargestOddNo {

    public static String largestOddNumber(String num) {

        //checking from the last digit
        for (int i = num.length() - 1; i >= 0; i--) {

            int digit = num.charAt(i) - '0';

            // Checking if the digit is odd
            if (digit % 2 != 0) {
                return num.substring(0, i + 1);
            }
        }

        // No odd digit found
        return "";
    }

    public static void main(String[] args) {

        String num = "35420";

        System.out.println(largestOddNumber(num));
    }
}
