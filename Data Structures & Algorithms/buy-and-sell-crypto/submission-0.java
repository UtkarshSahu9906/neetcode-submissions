class Solution {
    public int maxProfit(int[] prices) {
        int min =prices[0];
        int max=0;

        for(int val:prices){
                        min = Math.min(min,val);

                        max = Math.max(max,val-min);


        }
        return max;
        
    }
}
