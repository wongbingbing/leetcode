package leetcode.p0045_jump_game_ii;

/**
 * 思路：按层 BFS + 贪心。
 *
 * 第 k 层 = 恰好跳 k 次能到达的所有下标，每一层都是一段连续区间 [left, right]。
 *   - 下一层的左边界 = 当前层右边界 + 1（前面的下标在更早的层已经能到）。
 *   - 下一层的右边界 = 当前层里所有 i + nums[i] 的最大值。
 * 某一层的最远位置 >= n - 1 时，层数就是最少跳跃次数。
 *
 * 贪心体现在：不记录每个位置具体怎么跳，只记录这一层"最远能到哪"。
 * n == 1 时已经在终点，不用跳，返回 0。
 *
 * 更简洁的写法：一次扫描，维护 currentEnd（当前层右边界）和 farthest（下一层最远），
 * 扫到 i == currentEnd 时 jumps++、currentEnd = farthest，循环只到 n - 2。
 *
 * 时间 O(n)（每个下标只被扫一次），空间 O(1)。
 */
public class Solution {
    public int jump(int[] nums) {
        if (nums.length == 1) {
            return 0;
        }

        int leftBoundary = 0;
        int rightBoundary = 0;

        for (int layer = 1; layer < nums.length; layer++) {
            int nextBoundary = rightBoundary;
            for (int i = leftBoundary; i <= rightBoundary; i++) {
                nextBoundary = Math.max(nextBoundary, nums[i] + i);
            }

            if (nextBoundary >= nums.length - 1) {
                return layer;
            }

            leftBoundary = rightBoundary + 1;
            rightBoundary = nextBoundary;
        }

        return -1;
    }
}
