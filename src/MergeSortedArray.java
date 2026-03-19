import java.util.Arrays;

/**
 * Problem: Merge Sorted Array
 * You are given two integer arrays nums1 and nums2, sorted in non-decreasing order,
 * and two integers m and n, representing the number of valid elements in nums1 and nums2 respectively.
 * Merge nums2 into nums1 as one sorted array in-place.
 * 
 * Time Complexity: O(m + n)
 * Space Complexity: O(1)
 */
public class MergeSortedArray {
    
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        // Start from the end and work backwards
        int p1 = m - 1;
        int p2 = n - 1;
        int p = m + n - 1;
        
        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                nums1[p] = nums2[p2];
                p2--;
            }
            p--;
        }
        
        // If there are remaining elements in nums2, copy them
        while (p2 >= 0) {
            nums1[p] = nums2[p2];
            p2--;
            p--;
        }
    }
    
    public static void main(String[] args) {
        // Test case 1: Normal merge
        int[] nums1_1 = {1, 2, 3, 0, 0, 0};
        int[] nums2_1 = {2, 5, 6};
        merge(nums1_1, 3, nums2_1, 3);
        System.out.println("Test 1: " + Arrays.toString(nums1_1)); // [1, 2, 2, 3, 5, 6]
        
        // Test case 2: Nums1 larger values
        int[] nums1_2 = {4, 5, 6, 0, 0, 0};
        int[] nums2_2 = {1, 2, 3};
        merge(nums1_2, 3, nums2_2, 3);
        System.out.println("Test 2: " + Arrays.toString(nums1_2)); // [1, 2, 3, 4, 5, 6]
        
        // Test case 3: Nums2 is empty
        int[] nums1_3 = {1};
        int[] nums2_3 = {};
        merge(nums1_3, 1, nums2_3, 0);
        System.out.println("Test 3: " + Arrays.toString(nums1_3)); // [1]
        
        // Test case 4: Nums1 is empty (in valid range)
        int[] nums1_4 = {0};
        int[] nums2_4 = {1};
        merge(nums1_4, 0, nums2_4, 1);
        System.out.println("Test 4: " + Arrays.toString(nums1_4)); // [1]
        
        // Test case 5: Overlapping values
        int[] nums1_5 = {1, 3, 5, 0, 0, 0};
        int[] nums2_5 = {2, 4, 6};
        merge(nums1_5, 3, nums2_5, 3);
        System.out.println("Test 5: " + Arrays.toString(nums1_5)); // [1, 2, 3, 4, 5, 6]
    }
}
