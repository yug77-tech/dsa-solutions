import java.util.HashSet;
import java.util.Set;

/**
 * Problem: Contains Duplicate
 * Given an integer array nums, return true if any value appears 
 * at least twice in the array, and return false if every element is distinct.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class ContainsDuplicate {
    
    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);
        }
        
        return false;
    }
    
    public static void main(String[] args) {
        // Test case 1: Array with duplicate
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("Test 1: " + containsDuplicate(nums1)); // true
        
        // Test case 2: Array without duplicate
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Test 2: " + containsDuplicate(nums2)); // false
        
        // Test case 3: Array with duplicate at end
        int[] nums3 = {99, 99};
        System.out.println("Test 3: " + containsDuplicate(nums3)); // true
        
        // Test case 4: Single element
        int[] nums4 = {1};
        System.out.println("Test 4: " + containsDuplicate(nums4)); // false
        
        // Test case 5: Multiple duplicates
        int[] nums5 = {1, 2, 3, 1, 2, 3};
        System.out.println("Test 5: " + containsDuplicate(nums5)); // true
    }
}
