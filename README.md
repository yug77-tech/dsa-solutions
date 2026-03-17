# DSA Solutions in Java

A collection of Data Structures and Algorithms (DSA) solutions in Java. This repository contains well-commented implementations of fundamental algorithms with test cases.

## Problems Solved

### 1. Two Sum
**File:** [TwoSum.java](src/TwoSum.java)

**Problem:** Given an array of integers and a target, find the indices of two numbers that add up to the target.

**Approach:** Hash Map (Dictionary) based solution
- Store numbers we've seen in a HashMap as we iterate
- For each number, check if its complement (target - current) exists
- Time Complexity: O(n) | Space Complexity: O(n)

**Example:**
```
Input: nums = [2, 7, 11, 15], target = 9
Output: [0, 1]
Explanation: nums[0] + nums[1] = 2 + 7 = 9
```

### 2. Palindrome Number
**File:** [PalindromeNumber.java](src/PalindromeNumber.java)

**Problem:** Determine if an integer is a palindrome (reads the same forwards and backwards).

**Approach:** Integer Reversal with space-efficient logic
- Reverse half of the number and compare
- Handles edge cases: negative numbers, numbers ending with 0
- Time Complexity: O(log n) | Space Complexity: O(1)

**Example:**
```
Input: x = 121
Output: true

Input: x = -121
Output: false
Explanation: reads as "121-" from right to left, not a palindrome
```

### 3. Reverse String
**File:** [ReverseString.java](src/ReverseString.java)

**Problem:** Reverse a character array in-place without allocating extra space.

**Approach:** Two-pointer technique
- Use left and right pointers
- Swap characters until pointers meet
- Time Complexity: O(n) | Space Complexity: O(1)

**Example:**
```
Input: s = ['h','e','l','l','o']
Output: ['o','l','l','e','h']
```

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Terminal or IDE (VS Code, IntelliJ, etc.)

### Compilation and Execution

#### Using Terminal
```bash
cd src/

# Compile
javac TwoSum.java
javac PalindromeNumber.java
javac ReverseString.java

# Run
java TwoSum
java PalindromeNumber
java ReverseString
```

#### Using IDE
1. Open the project in your IDE
2. Open any `.java` file from the `src/` directory
3. Right-click and select "Run" or use keyboard shortcut

### Sample Output
```
Test 1: [0, 1]
Test 2: [1, 2]
Test 3: [0, 1]

Is 121 a palindrome? true
Is 123 a palindrome? false
Is 9 a palindrome? true
Is -121 a palindrome? false
Is 0 a palindrome? true

Test 1: [o, l, l, e, h]
Test 2: [a]
Test 3: [b, A]
Test 4: []
```

## Key Concepts

- **Two Sum:** Hash Map, Time-Space Tradeoff
- **Palindrome Number:** Two-Pointer, Math Operations
- **Reverse String:** In-place Manipulation, Two-Pointer

## Algorithm Complexity Analysis

| Problem | Time | Space | Technique |
|---------|------|-------|-----------|
| Two Sum | O(n) | O(n) | HashMap |
| Palindrome Number | O(log n) | O(1) | Math |
| Reverse String | O(n) | O(1) | Two-Pointer |

## Author
Created as part of DSA practice

## License
MIT
