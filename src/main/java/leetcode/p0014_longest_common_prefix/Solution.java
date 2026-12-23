package leetcode.p0014_longest_common_prefix;

/**
 * 思路：纵向扫描。把字符串一行行叠起来，从下标 0 开始一列一列地看。
 *
 * <pre>
 * 下标   0 1 2 3 4 5
 *       f l o w e r
 *       f l o w
 *       f l i g h t
 *       ✓ ✓ ✗  → 停，答案是 "fl"
 * </pre>
 *
 * 每一列都以第一个字符串的字符为标准，看其他字符串在同一下标上是不是也是它。
 * 只要有一个不一样，前面已经通过的 i 个字符就是答案。
 *
 * 写法上的三个简化：
 * 1. 发现不一样就直接 return，不用 break（break 只能跳出内层循环）。
 * 2. 不需要 StringBuilder：公共前缀一定是第一个字符串的开头一段，
 *    用 substring(0, i) 截取即可（不包含下标 i，正好 i 个字符）。
 * 3. 第一个字符串是标准，在外层取好字符，内层从 j = 1 开始比。
 *
 * 边界：
 * - 字符串长短不一：某个字符串没有下标 i 了，也算"不一样"。
 *   长度判断必须写在 charAt(i) 前面，否则会越界。
 * - 第一个字符串整个扫完都没遇到不一样的（如 ["ab", "abc"]，或只有一个字符串），
 *   答案就是它本身。
 *
 * 时间 O(所有字符串的总长度)，额外空间 O(1)（不算返回的字符串）。
 */
public class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];
        for (int i = 0; i < first.length(); i++) {
            char current = first.charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (strs[j].length() <= i || strs[j].charAt(i) != current) {
                    return first.substring(0, i);
                }
            }
        }

        return first;
    }
}
