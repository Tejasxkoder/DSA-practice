import java.util.*;

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int v : nums) total += v;  

        long prefix = 0;
        int bestIdx = 0;
        long bestDiff = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            prefix += nums[i];

            long leftAvg = prefix / (i + 1);                     // floor division
            long rightAvg = 0;
            int rightCount = n - i - 1;
            if (rightCount != 0) {
                long suffix = total - prefix;
                rightAvg = suffix / rightCount;
            }

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < bestDiff) {
                bestDiff = diff;
                bestIdx = i;
            }
        }
        return bestIdx;
    }
}