
package Strings;

public class ReverseAString {

    // Reverse the character array using two pointers
    public void reverseString(char[] s) {

        int n = s.length;

        for (int i = 0; i < n / 2; i++) {

            char temp = s[i];

            s[i] = s[n - i - 1];

            s[n - i - 1] = temp;
        }
    }

    public static void main(String[] args) {

        char[] s = {'h', 'e', 'l', 'l', 'o'};

        ReverseAString obj = new ReverseAString();

        obj.reverseString(s);

        System.out.println("Reversed String: " + new String(s));
    }
}
