class Solution 
{
    int[] dp=new int[10001];
    private int combinationSum(int[] nums,int target)
    {
        if(target==0)
        return 1;

        if(dp[target]!=-1)
        return dp[target];

        int count=0;
        for(int num:nums)
        {
            if(num<=target)
            count+=combinationSum(nums,target-num);
        }
        return dp[target]=count;
    }
    public int combinationSum4(int[] nums, int target) 
    {
        Arrays.fill(dp,-1);
        return combinationSum(nums,target);    
    }
}