import java.util.Arrays;

/**
 * Problem: Rotate Array
 * Given an integer array nums, rotate the array to the right by k steps,
 * where k is non-negative.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class RotateArray {
    
    // Helper method to reverse array from index start to end
    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
    
    public static void rotate(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return;
        }
        
        // Normalize k to be within array length
        k = k % nums.length;
        
        // Reverse entire array
        reverse(nums, 0, nums.length - 1);
        
        // Reverse first k elements
        reverse(nums, 0, k - 1);
        
        // Reverse remaining elements
        reverse(nums, k, nums.length - 1);
    }
    
    public static void main(String[] args) {
        // Test case 1: Rotate by 3
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
        rotate(nums1, 3);
        System.out.println("Test 1: " + Arrays.toString(nums1)); // [5, 6, 7, 1, 2, 3, 4]
        
        // Test case 2: Rotate by 2
        int[] nums2 = {-1, -100, 3, 99};
        rotate(nums2, 2);
        System.out.println("Test 2: " + Arrays.toString(nums2)); // [3, 99, -1, -100]
        
        // Test case 3: Rotate by 0
        int[] nums3 = {1, 2, 3};
        rotate(nums3, 0);
        System.out.println("Test 3: " + Arrays.toString(nums3)); // [1, 2, 3]
        
        // Test case 4: Rotate by length
        int[] nums4 = {1, 2, 3, 4, 5};
        rotate(nums4, 5);
        System.out.println("Test 4: " + Arrays.toString(nums4)); // [1, 2, 3, 4, 5]
        
        // Test case 5: Rotate by more than length
        int[] nums5 = {1, 2, 3, 4, 5};
        rotate(nums5, 7); // Same as rotating by 2
        System.out.println("Test 5: " + Arrays.toString(nums5)); // [4, 5, 1, 2, 3]
    }
}
