/**
 * Problem: Maximum Subarray
 * Given an integer array nums, find the subarray with the largest sum, and return its sum.
 * A subarray is a contiguous non-empty sequence of elements within an array.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class MaxSubArray {
    
    public static int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int maxSum = nums[0];
        int currentSum = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return maxSum;
    }
    
    public static void main(String[] args) {
        // Test case 1: Mixed positive and negative
        int[] nums1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Test 1: " + maxSubArray(nums1)); // 6 ([4, -1, 2, 1])
        
        // Test case 2: All positive
        int[] nums2 = {5, 4, -1, 7, 8};
        System.out.println("Test 2: " + maxSubArray(nums2)); // 23
        
        // Test case 3: All negative
        int[] nums3 = {-5, -2, -8, -1, -4};
        System.out.println("Test 3: " + maxSubArray(nums3)); // -1
        
        // Test case 4: Single element
        int[] nums4 = {1};
        System.out.println("Test 4: " + maxSubArray(nums4)); // 1
        
        // Test case 5: Two elements
        int[] nums5 = {-1, -2};
        System.out.println("Test 5: " + maxSubArray(nums5)); // -1
    }
}
