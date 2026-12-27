package LeetCode75;

public class MergeStringsAlternately {

    public String mergeAlternately(String word1, String word2) {
        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < word1.length() || i < word2.length()) {
            if (i < word1.length()) {
                result.append(word1.charAt(i));
            }

            if (i < word2.length()) {
                result.append(word2.charAt(i));
            }

            i++;
        }

        return result.toString();
    }

    public static void main(String[] args) {
        MergeStringsAlternately obj = new MergeStringsAlternately();

        System.out.println(obj.mergeAlternately("abc", "pqr"));
        System.out.println(obj.mergeAlternately("ab", "pqrs"));
        System.out.println(obj.mergeAlternately("abcd", "pq"));
    }
}
