class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int buy = prices[0];

        for(int x: prices){
            if(buy>x) buy = x;
            profit = Math.max(profit, x-buy);
        }

        return profit;
    }
}
