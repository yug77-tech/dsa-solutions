/**
 * Problem: Majority Element
 * Given an array nums of size n, return the majority element.
 * The majority element is the element that appears more than n / 2 times.
 * You may assume that the majority element always exists in the array.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class MajorityElement {
    
    public static int majorityElement(int[] nums) {
        int count = 0;
        int candidate = 0;
        
        // Boyer-Moore Voting Algorithm
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        
        return candidate;
    }
    
    public static void main(String[] args) {
        // Test case 1: Majority at different positions
        int[] nums1 = {3, 2, 3};
        System.out.println("Test 1: " + majorityElement(nums1)); // 3
        
        // Test case 2: Larger array
        int[] nums2 = {2, 2, 1, 1, 1, 2, 2};
        System.out.println("Test 2: " + majorityElement(nums2)); // 2
        
        // Test case 3: Single element
        int[] nums3 = {1};
        System.out.println("Test 3: " + majorityElement(nums3)); // 1
        
        // Test case 4: All same elements
        int[] nums4 = {5, 5, 5, 5};
        System.out.println("Test 4: " + majorityElement(nums4)); // 5
        
        // Test case 5: Clear majority
        int[] nums5 = {1, 1, 1, 2, 3, 4, 5};
        System.out.println("Test 5: " + majorityElement(nums5)); // 1
    }
}
