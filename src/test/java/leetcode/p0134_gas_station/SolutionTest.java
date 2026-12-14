package leetcode.p0134_gas_station;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void example1() {
        assertEquals(3, solution.canCompleteCircuit(
                new int[]{1, 2, 3, 4, 5},
                new int[]{3, 4, 5, 1, 2}));
    }

    @Test
    void example2() {
        assertEquals(-1, solution.canCompleteCircuit(
                new int[]{2, 3, 4},
                new int[]{3, 4, 3}));
    }
}
