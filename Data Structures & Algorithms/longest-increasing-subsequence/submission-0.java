class Solution 
{
     int[][] dp;
    private int calcLIS(int[] nums,int prev,int curr,int[][] dp)
    {
        if(curr>=nums.length)
        return 0;

        if(dp[prev+1][curr]!=-1)
        return dp[prev+1][curr];

        int include=0,exclude=0;
        if(prev==-1 || nums[curr]>nums[prev])
        include=1+calcLIS(nums,curr,curr+1,dp);

        exclude=calcLIS(nums,prev,curr+1,dp);

        return dp[prev+1][curr]=Math.max(include,exclude);
    }
    public int lengthOfLIS(int[] nums) 
    {
        int numsLength=nums.length;
        dp=new int[numsLength+1][numsLength+1];
        for(int[] arr:dp)
        Arrays.fill(arr,-1);

        return calcLIS(nums,-1,0,dp);
    }
}