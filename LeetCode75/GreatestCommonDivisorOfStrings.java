package LeetCode75;

public class GreatestCommonDivisorOfStrings {

    public String gcdOfStrings(String str1, String str2) {

        // Checking whether a common pattern exists
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        // Find the GCD of both string lengths
        int gcd = gcd(str1.length(), str2.length());

        // Extract the common repeating string
        return str1.substring(0, gcd);
    }

    // Helper method to calculate GCD
    public int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }

    public static void main(String[] args) {

        GreatestCommonDivisorOfStrings obj =
                new GreatestCommonDivisorOfStrings();

        System.out.println(obj.gcdOfStrings("ABCABC", "ABC"));
        System.out.println(obj.gcdOfStrings("ABABAB", "ABAB"));
        System.out.println(obj.gcdOfStrings("LEET", "CODE"));
    }
}