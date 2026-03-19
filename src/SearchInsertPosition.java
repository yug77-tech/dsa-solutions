/**
 * Problem: Search Insert Position
 * Given a sorted array and a target value, return the index if the target is found.
 * If not, return the index where it would be if it were inserted in order.
 * 
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */
public class SearchInsertPosition {
    
    public static int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return left; // Position to insert
    }
    
    public static void main(String[] args) {
        // Test case 1: Target found
        int[] nums1 = {1, 3, 5, 6};
        System.out.println("Test 1 (target=5): " + searchInsert(nums1, 5)); // 2
        
        // Test case 2: Insert at beginning
        int[] nums2 = {1, 3, 5, 6};
        System.out.println("Test 2 (target=0): " + searchInsert(nums2, 0)); // 0
        
        // Test case 3: Insert in middle
        int[] nums3 = {1, 3, 5, 6};
        System.out.println("Test 3 (target=4): " + searchInsert(nums3, 4)); // 2
        
        // Test case 4: Insert at end
        int[] nums4 = {1, 3, 5, 6};
        System.out.println("Test 4 (target=7): " + searchInsert(nums4, 7)); // 4
        
        // Test case 5: Single element
        int[] nums5 = {1};
        System.out.println("Test 5 (target=1): " + searchInsert(nums5, 1)); // 0
    }
}
