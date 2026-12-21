package leetcode.p0012_integer_to_roman;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void example1() {
        assertEquals("MMMDCCXLIX", solution.intToRoman(3749));
    }

    @Test
    void example2() {
        assertEquals("LVIII", solution.intToRoman(58));
    }

    @Test
    void example3() {
        assertEquals("MCMXCIV", solution.intToRoman(1994));
    }
}
