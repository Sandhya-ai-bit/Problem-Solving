package BasicHashing;

import java.util.HashMap;

public class SumHighestAndLowestFrequency {

    public static int sumHighestAndLowestFrequency(int[] nums) {

        int n = nums.length;

        int maxFreq = 0;
        int minFreq = n;

        HashMap<Integer, Integer> mpp = new HashMap<>();

        // Count frequency
        for (int i = 0; i < n; i++) {
            int num = nums[i];

            mpp.put(num, mpp.getOrDefault(num, 0) + 1);
        }

        // Find highest and lowest frequency
        for (int freq : mpp.values()) {
            maxFreq = Math.max(maxFreq, freq);
            minFreq = Math.min(minFreq, freq);
        }

        return maxFreq + minFreq;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 2, 3, 3, 3};

        System.out.println(sumHighestAndLowestFrequency(nums));
    }
}