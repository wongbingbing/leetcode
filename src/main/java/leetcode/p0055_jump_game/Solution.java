package leetcode.p0055_jump_game;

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
