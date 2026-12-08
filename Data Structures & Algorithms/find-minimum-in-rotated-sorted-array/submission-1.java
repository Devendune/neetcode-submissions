class Solution {
    public int findMin(int[] nums) 
    {
        // the crux is that in case the mid is greater than end this means that the array is not sorted  
        int start=0;
        int end=nums.length-1;

        if(nums[start]<nums[end])
        return nums[start];

        while(start<end)
        {
            int mid=start+(end-start)/2;
            if(nums[mid]>nums[end])
            start=mid+1;

            else
            end=mid;
        }
        return nums[start];
    }
}
