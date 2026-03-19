/**
 * Problem: Best Time to Buy and Sell Stock
 * You are given an array prices where prices[i] is the price of a given stock on the ith day.
 * Find the maximum profit you can achieve. You may complete at most one transaction 
 * (buy one and sell one share of the stock).
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class BestTimeToBuyAndSellStock {
    
    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }
        
        int minPrice = prices[0];
        int maxProfit = 0;
        
        for (int i = 1; i < prices.length; i++) {
            int currentPrice = prices[i];
            int profit = currentPrice - minPrice;
            
            maxProfit = Math.max(maxProfit, profit);
            minPrice = Math.min(minPrice, currentPrice);
        }
        
        return maxProfit;
    }
    
    public static void main(String[] args) {
        // Test case 1: Normal case with profit
        int[] prices1 = {7, 1, 5, 3, 6, 4};
        System.out.println("Test 1: " + maxProfit(prices1)); // 5 (buy at 1, sell at 6)
        
        // Test case 2: Decreasing prices
        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println("Test 2: " + maxProfit(prices2)); // 0 (no profit possible)
        
        // Test case 3: Profit at end
        int[] prices3 = {2, 4, 1, 7, 5, 11};
        System.out.println("Test 3: " + maxProfit(prices3)); // 10 (buy at 1, sell at 11)
        
        // Test case 4: Two prices
        int[] prices4 = {3, 2};
        System.out.println("Test 4: " + maxProfit(prices4)); // 0
        
        // Test case 5: Two prices with profit
        int[] prices5 = {2, 4};
        System.out.println("Test 5: " + maxProfit(prices5)); // 2
    }
}
