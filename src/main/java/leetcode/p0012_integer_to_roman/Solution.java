package leetcode.p0012_integer_to_roman;

/**
 * 思路：13 个符号 + 贪心（每次选不超过当前数的最大符号）。
 *
 * 题目的三条规则直接翻译也能做：拆出每个数位，4 / 9 开头的用减法形式，其余的用贪心。
 * 更简单的做法：把 6 种减法形式（CM、CD、XC、XL、IX、IV）也当成普通符号，
 * 和 7 个基本符号一起按从大到小排好，共 13 个。这样只用贪心就够了，
 * 4 和 9 会自动选到减法组合，不用拆数位，也不用单独判断。
 *
 * 用两个下标一一对应的数组 values / symbols（HashMap 不保证顺序）：
 *   - 下标只往前走：当前数 < values[i] 就跳到下一个更小的符号，不用每次从头找。
 *   - 当前数 >= values[i]：商 quotient = 这个符号要写几次（最多 3 次），
 *     余数 remainder 留给后面更小的符号处理。
 *
 * 为什么贪心是对的：题目规则本身就是"选能减掉的最大符号"；
 * 而且贪心先用完高位符号再处理低位，每一位上 0–9 的写法都能逐个验证正确。
 *
 * 标准罗马数字最大到 3999（MMMCMXCIX）：M 最多连续 3 次，且没有比 M 更大的符号。
 *
 * 时间 O(1)，空间 O(1)（num <= 3999，最多 13 个符号、结果长度有上限）。
 */
public class Solution {

    String[] symbols = new String[]{"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    int[] values = new int[]{1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

    public String intToRoman(int num) {
        int i = 0;
        int dividend = num;
        StringBuilder romanBuilder = new StringBuilder();
        while(dividend > 0) {
            while(dividend < values[i]) {
                i++;
            }

            int quotient = dividend / values[i];
            int remainder = dividend % values[i];

            while(quotient > 0) {
                romanBuilder.append(symbols[i]);
                quotient--;
            }

            dividend = remainder;
        }

        return romanBuilder.toString();
    }
}
