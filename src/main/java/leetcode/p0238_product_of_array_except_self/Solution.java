package leetcode.p0238_product_of_array_except_self;

/**
 * 思路：前缀积 × 后缀积。
 *
 * 题目不允许用除法，所以不能"总乘积 / nums[i]"。
 * 观察：除 nums[i] 以外的乘积 = nums[i] 左边所有数的乘积 × nums[i] 右边所有数的乘积。
 *   1. 从左往右算 prefix[i] = nums[0..i-1] 的乘积（不含自己），prefix[0] = 1。
 *   2. 从右往左算 suffix[i] = nums[i+1..n-1] 的乘积（不含自己），suffix[n-1] = 1。
 *   3. answer[i] = prefix[i] × suffix[i]。
 * 每个前缀积都由前一个乘上一个数得到，不用从头重算，所以每遍都是 O(n)。
 *
 * 套路：每个位置的答案只取决于左边和右边 → 左右各扫一遍再合并（同 #42、#135）。
 *
 * Follow up（O(1) 额外空间）：先把前缀积直接存进 answer，
 * 再从右往左用一个变量累乘后缀积，乘到 answer 上。
 *
 * 时间 O(n)，空间 O(n)。
 */
public class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefixProductArray = new int[nums.length];
        int[] suffixProductArray = new int[nums.length];

        int prefixProduct = 1;
        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                prefixProductArray[i] = 1;
            } else {
                prefixProduct = prefixProduct * nums[i - 1];
                prefixProductArray[i] = prefixProduct;
            }
        }

        int suffixProduct = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            if (i == nums.length - 1) {
                suffixProductArray[i] = 1;
            } else {
                suffixProduct = suffixProduct * nums[i + 1];
                suffixProductArray[i] = suffixProduct;
            }
        }

        int[] productExceptSelfArray = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            productExceptSelfArray[i] = prefixProductArray[i] * suffixProductArray[i];
        }

        return productExceptSelfArray;
    }
}
