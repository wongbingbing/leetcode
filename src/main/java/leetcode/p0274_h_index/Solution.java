package leetcode.p0274_h_index;

/**
 * 思路：计数（借用计数排序的"计数"那一步）。
 *
 * h-index 定义：满足"至少有 h 篇论文、每篇被引用至少 h 次"的最大 h。
 *   - h 最大只能是 n（论文总数），所以引用数 > n 的论文都可以当成 n 来算。
 *   - 开 n + 1 个桶（下标 0 到 n），桶 k = 引用数为 k 的论文篇数，引用数 >= n 的都放进桶 n。
 *   - 每篇论文只放进自己的一个桶，不往前面的桶加（否则会退化成 O(n²)）。
 * 然后从桶 n 往桶 0 走，累加篇数 paperSum = 引用数 >= i 的论文篇数，
 * 第一次出现 paperSum >= i 时，i 就是答案。
 *
 * 和教科书计数排序的区别：桶数由数组长度 n 决定（不是由最大值决定），
 * 并且不输出排好序的数组，而是从大到小累加。
 *
 * 其他解法：从大到小排序后，第 h 篇的引用数 >= h 就说明 h 成立，O(n log n)。
 *
 * 时间 O(n)，空间 O(n)。
 */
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
