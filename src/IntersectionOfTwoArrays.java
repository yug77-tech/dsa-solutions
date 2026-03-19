import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

/**
 * Problem: Intersection of Two Arrays
 * Given two integer arrays nums1 and nums2, return an array of their intersection.
 * Each element in the result must appear as many times as it shows in both arrays.
 * You may return the result in any order.
 * 
 * Time Complexity: O(m + n)
 * Space Complexity: O(min(m, n))
 */
public class IntersectionOfTwoArrays {
    
    public static int[] intersect(int[] nums1, int[] nums2) {
        // Ensure nums1 is the smaller array
        if (nums1.length > nums2.length) {
            return intersect(nums2, nums1);
        }
        
        Map<Integer, Integer> map = new HashMap<>();
        
        // Count elements in nums1
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        int[] result = new int[nums1.length];
        int index = 0;
        
        // Check nums2 elements
        for (int num : nums2) {
            if (map.containsKey(num) && map.get(num) > 0) {
                result[index++] = num;
                map.put(num, map.get(num) - 1);
            }
        }
        
        return Arrays.copyOf(result, index);
    }
    
    public static void main(String[] args) {
        // Test case 1: Multiple common elements
        int[] nums1_1 = {1, 2, 2, 1};
        int[] nums2_1 = {2, 2};
        System.out.println("Test 1: " + Arrays.toString(intersect(nums1_1, nums2_1))); // [2, 2]
        
        // Test case 2: Multiple different intersections
        int[] nums1_2 = {4, 9, 5};
        int[] nums2_2 = {9, 4, 9, 8, 4};
        System.out.println("Test 2: " + Arrays.toString(intersect(nums1_2, nums2_2))); // [4, 9] or [9, 4]
        
        // Test case 3: No intersection
        int[] nums1_3 = {1, 2, 3};
        int[] nums2_3 = {4, 5, 6};
        System.out.println("Test 3: " + Arrays.toString(intersect(nums1_3, nums2_3))); // []
        
        // Test case 4: All elements match
        int[] nums1_4 = {1, 2, 3};
        int[] nums2_4 = {1, 2, 3};
        System.out.println("Test 4: " + Arrays.toString(intersect(nums1_4, nums2_4))); // [1, 2, 3]
        
        // Test case 5: Single element
        int[] nums1_5 = {1};
        int[] nums2_5 = {1, 1};
        System.out.println("Test 5: " + Arrays.toString(intersect(nums1_5, nums2_5))); // [1]
    }
}
