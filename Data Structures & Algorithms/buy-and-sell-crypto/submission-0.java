class Solution {
    public int maxProfit(int[] prices) {
        int n =prices.length;
        int start =0;
        int end =1;
        int max_profit=0;
        while(end < n){
            if(prices[end]>prices[start]){
                int profit = prices[end]-prices[start];
                max_profit= Math.max(max_profit,profit);
            }
            else {
                start =end;
            }
            end++;
        }
        return max_profit;
    }
}
