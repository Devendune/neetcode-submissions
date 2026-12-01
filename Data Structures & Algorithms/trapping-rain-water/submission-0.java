class Solution {
    public int trap(int[] height) 
    {
        int heightsLength=height.length;
        int[] leftMax=new int[heightsLength];
        int[] rightMax=new int[heightsLength];
        int answer=0;

        leftMax[0]=height[0];
        rightMax[heightsLength-1]=height[heightsLength-1];

        for(int counter=1;counter<heightsLength;counter++)
        {
            leftMax[counter]=Math.max(leftMax[counter-1],height[counter]);
        }

        for(int counter=heightsLength-2;counter>=0;counter--)
        {
            rightMax[counter]=Math.max(rightMax[counter+1],height[counter]);
        }

        for(int answerCounter=0;answerCounter<heightsLength;answerCounter++)
        {
            answer+=Math.min(leftMax[answerCounter], rightMax[answerCounter])-height[answerCounter];
        }
        return answer;
    }
}