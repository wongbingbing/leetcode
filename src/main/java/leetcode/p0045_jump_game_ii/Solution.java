package leetcode.p0045_jump_game_ii;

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
