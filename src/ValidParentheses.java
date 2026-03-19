import java.util.Stack;

/**
 * Problem: Valid Parentheses
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']',
 * determine if the input string is valid. An input string is valid if:
 * - Open brackets must be closed by the same type of brackets.
 * - Open brackets must be closed in the correct order.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n) for the stack
 */
public class ValidParentheses {
    
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                // Push opening brackets
                stack.push(c);
            } else {
                // Check closing brackets
                if (stack.isEmpty()) {
                    return false;
                }
                
                char top = stack.pop();
                if ((c == ')' && top != '(') || 
                    (c == '}' && top != '{') || 
                    (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        
        // Valid only if stack is empty
        return stack.isEmpty();
    }
    
    public static void main(String[] args) {
        // Test case 1: Valid simple parentheses
        String s1 = "()";
        System.out.println("Test 1: " + isValid(s1)); // true
        
        // Test case 2: Valid mixed parentheses
        String s2 = "()[]{}";
        System.out.println("Test 2: " + isValid(s2)); // true
        
        // Test case 3: Valid nested parentheses
        String s3 = "([{}])";
        System.out.println("Test 3: " + isValid(s3)); // true
        
        // Test case 4: Invalid - mismatched
        String s4 = "(]";
        System.out.println("Test 4: " + isValid(s4)); // false
        
        // Test case 5: Invalid - unclosed bracket
        String s5 = "(";
        System.out.println("Test 5: " + isValid(s5)); // false
        
        // Test case 6: Invalid - wrong order
        String s6 = "([)]";
        System.out.println("Test 6: " + isValid(s6)); // false
        
        // Test case 7: Empty string
        String s7 = "";
        System.out.println("Test 7: " + isValid(s7)); // true
    }
}
