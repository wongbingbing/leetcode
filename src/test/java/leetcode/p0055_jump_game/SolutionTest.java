package leetcode.p0055_jump_game;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void example1() {
        assertTrue(solution.canJump(new int[]{2, 3, 1, 1, 4}));
    }

    @Test
    void example2() {
        assertFalse(solution.canJump(new int[]{3, 2, 1, 0, 4}));
    }

    @Test
    void stuckAtStart() {
        assertFalse(solution.canJump(new int[]{0, 1}));
    }

    @Test
    void zeroAtLastIndex() {
        assertTrue(solution.canJump(new int[]{2, 0}));
    }
}
