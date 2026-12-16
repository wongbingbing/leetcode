package leetcode.p0013_roman_to_integer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void example1() {
        assertEquals(3, solution.romanToInt("III"));
    }

    @Test
    void example2() {
        assertEquals(58, solution.romanToInt("LVIII"));
    }

    @Test
    void example3() {
        assertEquals(1994, solution.romanToInt("MCMXCIV"));
    }
}
