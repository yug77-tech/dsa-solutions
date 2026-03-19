import java.util.Arrays;

/**
 * Problem: Remove Duplicates from Sorted Array
 * Given an integer array nums sorted in non-decreasing order, 
 * remove the duplicates in-place such that each unique element appears only once.
 * Return the number of unique elements.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class RemoveDuplicates {
    
    public static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int k = 1; // At least one element
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }
        
        return k;
    }
    
    public static void main(String[] args) {
        // Test case 1: Array with duplicates
        int[] nums1 = {1, 1, 2};
        int k1 = removeDuplicates(nums1);
        System.out.println("Test 1 - k=" + k1 + ", Array: " + Arrays.toString(Arrays.copyOf(nums1, k1))); // k=2, [1, 2]
        
        // Test case 2: More duplicates
        int[] nums2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k2 = removeDuplicates(nums2);
        System.out.println("Test 2 - k=" + k2 + ", Array: " + Arrays.toString(Arrays.copyOf(nums2, k2))); // k=5, [0, 1, 2, 3, 4]
        
        // Test case 3: No duplicates
        int[] nums3 = {1, 2, 3};
        int k3 = removeDuplicates(nums3);
        System.out.println("Test 3 - k=" + k3 + ", Array: " + Arrays.toString(Arrays.copyOf(nums3, k3))); // k=3, [1, 2, 3]
        
        // Test case 4: Single element
        int[] nums4 = {1};
        int k4 = removeDuplicates(nums4);
        System.out.println("Test 4 - k=" + k4 + ", Array: " + Arrays.toString(Arrays.copyOf(nums4, k4))); // k=1, [1]
        
        // Test case 5: All same elements
        int[] nums5 = {1, 1, 1, 1};
        int k5 = removeDuplicates(nums5);
        System.out.println("Test 5 - k=" + k5 + ", Array: " + Arrays.toString(Arrays.copyOf(nums5, k5))); // k=1, [1]
    }
}
