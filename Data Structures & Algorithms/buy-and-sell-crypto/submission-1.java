class Solution {
    public int maxProfit(int[] prices) {
        int buyPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            // If we find a smaller buy price, update it
            if (prices[i] < buyPrice) {
                buyPrice = prices[i];
            } else {
                // Otherwise check profit
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        return maxProfit;
    }
}
