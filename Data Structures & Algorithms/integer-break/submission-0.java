class Solution 
{
    int[] dp=new int[100];
    private int breakInteger(int n)
    {
        if(n==2 || n==1)
        return 1;

        if(dp[n]!=-1)
        return dp[n];

        int maxProd=0;
        for(int counter=1;counter<n;counter++)
        {
            int keepWhole=Math.max(n-counter,breakInteger(n-counter));
            maxProd=Math.max(maxProd,counter*keepWhole);  
        }
        return dp[n]=maxProd;
    }
    public int integerBreak(int n) 
    {
        Arrays.fill(dp,-1);
        return breakInteger(n);
    }
}