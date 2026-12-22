package leetcode.p0058_length_of_last_word;

/**
 * 思路：先 trim 去掉首尾空格，再用"总长度 − 不要的长度"。
 *
 * 不要的部分 = 最后一个空格以及它前面的所有字符。
 * 下标从 0 开始、长度从 1 开始，所以到某个位置为止的长度 = 下标 + 1：
 *   最后一个单词的长度 = 总长度 − (最后一个空格的下标 + 1)
 *                     = length − lastIndexOf(" ") − 1
 *
 * 例："Hello World" → 11 − (5 + 1) = 5。
 *
 * 边界：
 *   - 末尾有空格：必须先 trim，否则找到的是末尾的空格，结果为 0。
 *   - 只有一个单词：lastIndexOf 返回 -1，不要的长度 = -1 + 1 = 0，结果就是整个长度。
 *
 * 时间 O(n)，空间 O(n)（trim 会创建新字符串）。
 *
 * 另一种写法（空间 O(1)）：不调用 API，从末尾倒着数。
 * 先跳过末尾的空格，再数字母，直到碰到空格或走到字符串开头。
 */
public class Solution {
    public int lengthOfLastWord(String s) {
        String trim = s.trim();
        return trim.length() - trim.lastIndexOf(" ") - 1;
    }
}
