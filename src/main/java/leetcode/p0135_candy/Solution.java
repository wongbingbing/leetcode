package leetcode.p0135_candy;

/**
 * 思路：贪心 + 左右各扫一遍。
 *
 * "评分比相邻的人高，糖就要更多"是双向约束：每个孩子既要和左边比，也要和右边比。
 * 一次扫描只能照顾一个方向，所以拆成两遍：
 *   1. 左扫（从左往右）：比左边邻居评分高，就给"左边邻居的糖 + 1"，否则给 1。
 *      得到满足"左边约束"所需的最少糖数。
 *   2. 右扫（从右往左）：比右边邻居评分高，就给"右边邻居的糖 + 1"，否则给 1。
 *      得到满足"右边约束"所需的最少糖数。
 *   3. 每个孩子取两者的较大值：两个都是下限，取 max 才能同时满足，且不会多给。
 *
 * 贪心体现在：每一步都只给刚好够用的最少糖果（1 颗，或邻居 + 1），不多给。
 * 评分相等时没有约束，直接给 1。
 *
 * 时间 O(n)，空间 O(n)。
 */
class Solution {
    public int candy(int[] ratings) {
        int[] leftScan = new int[ratings.length];
        int[] rightScan = new int[ratings.length];

        // 左扫：只看左边邻居
        for (int i = 0; i < ratings.length; i++) {
            if (i == 0) {
                leftScan[i] = 1;
                continue;
            }

           if (ratings[i] > ratings[i - 1]) {
                leftScan[i] = leftScan[i - 1] + 1;
            } else {
               leftScan[i] = 1;
            }
        }

        // 右扫：只看右边邻居
        for (int i = ratings.length - 1; i >= 0; i--) {
            if (i == ratings.length - 1) {
                rightScan[i] = 1;
                continue;
            }

            if (ratings[i] > ratings[i + 1]) {
                rightScan[i] = rightScan[i + 1] + 1;
            } else {
                rightScan[i] = 1;
            }
        }

        // 合并：取两边要求的较大值，同时满足左右两个约束
        int sum = 0;
        for (int i = 0; i < ratings.length; i++) {
            sum += Math.max(leftScan[i], rightScan[i]);
        }

        return sum;
    }
}
