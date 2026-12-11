class Solution {
    public int maxSubArray(int[] nums) 
    {
        int currSum=0,maxSum=Integer.MIN_VALUE;
        if(nums.length==1)
        return nums[0];

        for(int num: nums)
        {
            if(currSum+num>num)
            currSum+=num;

            else
            currSum=num;

            maxSum=Math.max(maxSum,currSum);
        }
        return maxSum;
    }
}