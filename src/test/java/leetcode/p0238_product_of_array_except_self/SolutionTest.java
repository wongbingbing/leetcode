package leetcode.p0238_product_of_array_except_self;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void example1() {
        assertEquals(List.of(24, 12, 8, 6),
                toList(solution.productExceptSelf(new int[]{1, 2, 3, 4})));
    }

    @Test
    void example2() {
        assertEquals(List.of(0, 0, 9, 0, 0),
                toList(solution.productExceptSelf(new int[]{-1, 1, 0, -3, 3})));
    }

    private static List<Integer> toList(int[] nums) {
        List<Integer> result = new ArrayList<>();
        for (int num : nums) result.add(num);
        return result;
    }
}
