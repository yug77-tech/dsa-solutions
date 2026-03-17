/**
 * Problem: Palindrome Number
 * Given an integer x, return true if x is a palindrome, and false otherwise.
 * A palindrome is a number that reads the same forwards and backwards.
 * 
 * Time Complexity: O(log n) where n is the number
 * Space Complexity: O(1)
 */
public class PalindromeNumber {
    
    public static boolean isPalindrome(int x) {
        // Negative numbers are not palindromes
        // Numbers ending with 0 are not palindromes (except 0 itself)
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        
        int reversed = 0;
        while (x > reversed) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        
        // For even length numbers: x == reversed
        // For odd length numbers: x == reversed / 10
        return x == reversed || x == reversed / 10;
    }
    
    public static void main(String[] args) {
        // Test case 1: Palindrome
        int num1 = 121;
        System.out.println("Is " + num1 + " a palindrome? " + isPalindrome(num1)); // true
        
        // Test case 2: Not a palindrome
        int num2 = 123;
        System.out.println("Is " + num2 + " a palindrome? " + isPalindrome(num2)); // false
        
        // Test case 3: Single digit
        int num3 = 9;
        System.out.println("Is " + num3 + " a palindrome? " + isPalindrome(num3)); // true
        
        // Test case 4: Negative number
        int num4 = -121;
        System.out.println("Is " + num4 + " a palindrome? " + isPalindrome(num4)); // false
        
        // Test case 5: Zero
        int num5 = 0;
        System.out.println("Is " + num5 + " a palindrome? " + isPalindrome(num5)); // true
    }
}
