package leetcode.p0274_h_index;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void example1() {
        assertEquals(3, solution.hIndex(new int[]{3, 0, 6, 1, 5}));
    }

    @Test
    void example2() {
        assertEquals(1, solution.hIndex(new int[]{1, 3, 1}));
    }

    @Test
    void singlePaperManyCitations() {
        assertEquals(1, solution.hIndex(new int[]{100}));
    }

    @Test
    void allCitationsExceedLength() {
        assertEquals(2, solution.hIndex(new int[]{5, 5}));
    }
}
