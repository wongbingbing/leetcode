package leetcode.p0055_jump_game;

/**
 * 思路：贪心，维护"目前最远能到达的位置" maxPosition。
 *
 * 从左往右扫：
 *   - 如果 maxPosition < i，说明下标 i 根本到不了，后面的也到不了，返回 false。
 *   - 否则 i 可达，用 i + nums[i] 更新 maxPosition。
 * 扫完都没断，说明最后一个下标可达，返回 true。
 *
 * 注意：nums[i] 是"最多"能跳的步数，可以跳 0 到 nums[i] 之间的任意步，
 * 所以只要最远能到的位置覆盖了 i，i 就一定可达。
 *
 * 时间 O(n)，空间 O(1)。
 */
public class Solution {
    public boolean canJump(int[] nums) {
        int maxPosition = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (maxPosition < i) {
                return false;
            }

            maxPosition = Math.max(maxPosition, i + nums[i]);
        }

        return true;
    }
}
