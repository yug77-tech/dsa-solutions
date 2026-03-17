import java.util.Arrays;

/**
 * Problem: Reverse String
 * Given a character array s, reverse the string in-place.
 * Do not allocate extra space for another array.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1) - in-place reversal
 */
public class ReverseString {
    
    public static void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;
        
        while (left < right) {
            // Swap characters at left and right
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            
            left++;
            right--;
        }
    }
    
    public static void main(String[] args) {
        // Test case 1: Normal string
        char[] s1 = {'h', 'e', 'l', 'l', 'o'};
        reverseString(s1);
        System.out.println("Test 1: " + Arrays.toString(s1)); // [o, l, l, e, h]
        
        // Test case 2: Single character
        char[] s2 = {'a'};
        reverseString(s2);
        System.out.println("Test 2: " + Arrays.toString(s2)); // [a]
        
        // Test case 3: Two characters
        char[] s3 = {'A', 'b'};
        reverseString(s3);
        System.out.println("Test 3: " + Arrays.toString(s3)); // [b, A]
        
        // Test case 4: Empty array
        char[] s4 = {};
        reverseString(s4);
        System.out.println("Test 4: " + Arrays.toString(s4)); // []
    }
}
