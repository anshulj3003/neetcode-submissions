class Solution {
    public int maxProfit(int[] prices) {
        int buyingPrice = prices[0];
        int maxProfit = 0;

        for(int i=1;i<prices.length;i++){
            if(buyingPrice>prices[i]){
                buyingPrice = prices[i];
            }
            else{
                int currentProfit = prices[i] - buyingPrice;
                maxProfit = Math.max(maxProfit,currentProfit);
            }
        }
    return maxProfit;
    }
}
