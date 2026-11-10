package leetcode.p0055_jump_game;

public class Solution {
    public boolean canJump(int[] nums) {
        if (nums.length == 1) {
            return true;
        }

        int current = 0;
        while(true) {
            if (nums[current] == 0) {
                return false;
            }

            int nextPosition = current + nums[current] % nums.length;
            if (nextPosition == nums.length - 1) {
                return true;
            }

            if (nums[nextPosition] == -1) {
                return false;
            } else {
                nums[current] = -1;
                current = nextPosition;
            }
        }
    }
}
