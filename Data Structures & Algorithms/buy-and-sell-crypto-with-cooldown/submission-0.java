class Solution 
{
    private int[][] dp=new int[5001][2];
    private int cooldown(int[] prices,int index,int buy)
    {
        if(index>=prices.length)
        return 0;

        if(dp[index][buy]!=-1)
        return dp[index][buy];

        if(buy==1)
        {
            int buyStock=-prices[index]+cooldown(prices,index+1,0);
            int leaveStock=cooldown(prices,index+1,1);

            return dp[index][buy]=Math.max(buyStock,leaveStock);
        }
        else
        {
            int sellStock=prices[index]+cooldown(prices,index+2,1);
            int leaveStock=cooldown(prices,index+1,0);

            return dp[index][buy]=Math.max(sellStock,leaveStock);
        }
    }
    public int maxProfit(int[] prices) 
    {
        for(int[] arr:dp)
        {
            Arrays.fill(arr,-1);
        }

        return cooldown(prices,0,1);

    }
}
