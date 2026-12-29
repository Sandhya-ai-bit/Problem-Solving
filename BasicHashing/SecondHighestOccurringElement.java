
package BasicHashing;

import java.util.HashMap;
import java.util.Map;

public class SecondHighestOccurringElement {

    public static int secondHighestOccurringElement(int[] arr) {

        if (arr.length == 0) {
            return -1;
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = 0;
        int secondFreq = 0;

        int maxElement = -1;
        int secondElement = -1;

        // Find highest and second highest frequency
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int element = entry.getKey();
            int freq = entry.getValue();

            if (freq > maxFreq) {

                secondFreq = maxFreq;
                secondElement = maxElement;

                maxFreq = freq;
                maxElement = element;

            } else if (freq > secondFreq && freq < maxFreq) {

                secondFreq = freq;
                secondElement = element;

            } else if (freq == secondFreq && element < secondElement) {

                secondElement = element;
            }
        }

        return secondElement;
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 2, 2, 3, 3, 4};

        System.out.println(secondHighestOccurringElement(arr));
    }
}
