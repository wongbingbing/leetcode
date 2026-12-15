package leetcode.p0042_trapping_rain_water;

import java.util.ArrayList;

/**
 * 思路：按列算 + 左右各扫一遍（前缀最大值 / 后缀最大值）。
 *
 * 每一列能存的水 = min(左边最高的柱子, 右边最高的柱子) − 自己的高度。
 *   - "最高"指左边 / 右边任意远处的最高柱子，不是相邻的柱子。
 *   - 取较矮的那个：木桶原理，水位由短板决定，超过就会从矮的那边流走。
 *   - 结果 <= 0 说明这一列存不了水，跳过。
 *
 * 求每个位置的左边最高 / 右边最高：
 *   1. 从左往右：leftMax[i] = max(leftMax[i-1], height[i-1])（不含自己），leftMax[0] = 0。
 *   2. 从右往左：rightMax[i] = max(rightMax[i+1], height[i+1])（不含自己），rightMax[n-1] = 0。
 *   3. 再扫一遍，累加每一列的水。
 * 和 #238 同一个套路，只是把"乘积"换成了"最大值"。
 *
 * 另一种想法：按行（按高度一层层）算。第 h 层找最左、最右高度 >= h 的柱子 L、R，
 * 两者之间高度 < h 的位置各存一格水。正确，但复杂度 O(maxHeight × n)，会超时。
 *
 * Follow up（O(1) 额外空间）：双指针从两端往中间走，不开两个数组。
 *
 * 时间 O(n)，空间 O(n)。
 */
public class Solution {
    public int trap(int[] height) {
        int[] leftHeightArray = new int[height.length];
        int[] rightHeightArray = new int[height.length];

        int leftHeight = 0;
        for (int i = 0; i < height.length; i++) {
            if (i == 0) {
                leftHeightArray[i] = 0;
                continue;
            }

            leftHeight = Math.max(leftHeight, height[i - 1]);
            leftHeightArray[i] = leftHeight;
        }

        int rightHeight = 0;
        for (int i = height.length - 1; i >= 0; i--) {
            if (i == height.length - 1) {
                rightHeightArray[i] = 0;
                continue;
            }

            rightHeight = Math.max(rightHeight, height[i + 1]);
            rightHeightArray[i] = rightHeight;
        }

        int waters = 0;
        for (int i = 0; i < height.length; i++) {
            int currentWaters = Math.min(leftHeightArray[i], rightHeightArray[i]) - height[i];
            if (currentWaters > 0) {
                waters += currentWaters;
            }
        }

        return waters;
    }
}
