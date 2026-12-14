package leetcode.p0238_product_of_array_except_self;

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
