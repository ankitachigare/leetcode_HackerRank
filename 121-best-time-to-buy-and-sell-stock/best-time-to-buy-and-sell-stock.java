class Solution {
    public int maxProfit(int[] prices) {
        int min=prices[0],max=0,i;
        for(i=1;i<prices.length;i++){
            if(min>prices[i]){
                min=prices[i];
            }
            if (max < prices[i] - min) {
                max = prices[i] - min;
            }
        }
        return max;
    }
}