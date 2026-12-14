class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxprofit = 0;

        for ( int i =0; i< prices.length; i++) {
            minPrice = Math.min(minPrice, prices[i]);
            int Profit = prices[i] - minPrice;
            maxprofit = Math.max(maxprofit, Profit);
        }
        return maxprofit;
    }
}