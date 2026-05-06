class Solution {
    public int maxProfit(int[] prices) {

        int left = 0;
        int maxProfit = 0;
        int currentProfit = 0;

        for(int right = 0; right < prices.length ; right++){
            if(prices[left] > prices[right]){
                left = right;
            }
            else {
                currentProfit = prices[right] - prices[left];
                maxProfit = Math.max(currentProfit, maxProfit);
            }
        }

        return maxProfit;
        
    }
}
