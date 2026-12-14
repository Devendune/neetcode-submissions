class Solution {
    public int jump(int[] nums) 
    {
        int numsLength=nums.length,currEnd=0,furthestEnd=0,jumps=0;
        for(int counter=0;counter<nums.length-1;counter++)
        {
            furthestEnd=Math.max(furthestEnd,counter+nums[counter]);
            if(counter==currEnd)
            {
                jumps++;
                currEnd=furthestEnd;
            }
        }
        return jumps;
    }
}
