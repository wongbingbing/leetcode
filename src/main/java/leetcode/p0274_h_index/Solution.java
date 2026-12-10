package leetcode.p0274_h_index;

public class Solution {
    public int hIndex(int[] citations) {
        // 每个桶装引用次数（下标）对应的 paper（值）
        int[] buckets = new int[citations.length + 1];
        for (int i = 0; i < citations.length; i++) {
            if (citations[i] > citations.length) {
                int citation = buckets.length - 1;
                buckets[citation] = buckets[citation] + 1;
            } else {
                int citation = citations[i];
                buckets[citation] = buckets[citation] + 1;

            }
        }

        int paperSum = 0;
        for (int i = buckets.length - 1; i >= 0; i--) {
            paperSum += buckets[i];

            if (paperSum >= i) {
                return i;
            }
        }

        return 0;
    }
}
