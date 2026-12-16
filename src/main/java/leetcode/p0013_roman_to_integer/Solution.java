package leetcode.p0013_roman_to_integer;

import java.util.HashMap;
import java.util.Map;

/**
 * 思路：查表 + 和右边的字符比大小。
 *
 * 罗马数字正常是从大到小排列（XVI = 10 + 5 + 1）。
 * 只有 6 种减法组合（IV、IX、XL、XC、CD、CM）会出现"小的在大的左边"，
 * 而且每个组合只有两个字符、一小一大（题目保证输入合法）。
 * 一个罗马数字里正常写法和减法组合可以混在一起（MCMXCIV = M + CM + XC + IV），
 * 但规则是逐个字符判断的，所以不用单独处理每种组合：
 *
 *   从左往右扫，看当前字符和右边那一个字符：
 *     - 当前值 < 右边的值：减去当前值（它是减法组合里的小数字）。
 *     - 否则：加上当前值。
 *     - 最后一个字符右边没有字符，直接加上（先判断，避免越界）。
 *
 * 例：MCMXCIV → +1000 −100 +1000 −10 +100 −1 +5 = 1994。
 *
 * 其他写法：往回看（当前值 > 前一个值时，扣掉 2 × 前一个值），或者从右往左扫。
 *
 * 时间 O(n)，空间 O(1)。
 */
public class Solution {

    private static final Map<Character, Integer> charsMap = new HashMap<>();
    static {
        charsMap.put('I', 1);
        charsMap.put('V', 5);
        charsMap.put('X', 10);
        charsMap.put('L', 50);
        charsMap.put('C', 100);
        charsMap.put('D', 500);
        charsMap.put('M', 1000);
    }

    public int romanToInt(String s) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);
            Integer currentValue = charsMap.get(currentChar);
            if (i == s.length() - 1) {
                sum += currentValue;
                continue;
            }

            Character nextChar = s.charAt(i + 1);
            Integer nextValue = charsMap.get(nextChar);

            if (currentValue < nextValue) {
                sum -= currentValue;
            } else {
                sum += currentValue;
            }
        }

        return sum;
    }
}
