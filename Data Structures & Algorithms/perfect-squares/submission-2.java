class Solution 
{
    int[] dp=new int[10001];
    private int calculateSquares(int n)
    {
        if(n==0)
        return 0;

        if(dp[n]!=-1)
        return dp[n];

        int minValue=1000001;
        for(int counter=1;counter*counter<=n;counter++)
        {
            int squared=counter*counter;
            minValue=Math.min(minValue,1+calculateSquares(n-squared));
        }
        return dp[n]=minValue;
    }
    public int numSquares(int n) 
    {
        Arrays.fill(dp,-1);

        for (int i = 1; i <= n; i++) calculateSquares(i);   // warm up from small to large

        return dp[n];
    }
}