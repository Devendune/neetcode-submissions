class Solution 
{
    Stack<Integer> nextSmall=new Stack<>();
    Stack<Integer> prevSmall=new Stack<>();

    private void computeNextSmaller(int[] heights,int[] nextSmaller)
    {
        int heightsLength=heights.length;

        int counter=heightsLength-2;
        nextSmaller[heightsLength-1]=heightsLength;
        nextSmall.push(heightsLength-1);
        while(counter>=0)
        {
            while(nextSmall.size()!=0 && heights[counter]<=heights[nextSmall.peek()])
            nextSmall.pop();

            if(nextSmall.size()==0)
            {
                nextSmaller[counter]=heightsLength;
            }
            else
            {
                nextSmaller[counter]=nextSmall.peek();
            }
            nextSmall.push(counter);
            counter--;
        }
    }
    private void computePrevSmaller(int[] heights,int[] prevSmaller)
    {
        int heightsLength=heights.length;
        prevSmaller[0]=-1;
        int counter=1;
        prevSmall.push(0);
        while(counter<heightsLength)
        {
            while(prevSmall.size()!=0 && heights[counter]<=heights[prevSmall.peek()])
            prevSmall.pop();

            if(prevSmall.size()==0)
            {
                prevSmaller[counter]=-1;
            }
            else
            {
                prevSmaller[counter]=prevSmall.peek();
            }
            prevSmall.push(counter);
            counter++;
        }
    }

    public int largestRectangleArea(int[] heights) 
    {
      
        // we actually finding the prev smaller and the next smaller
        int heightsLength=heights.length,ans=0;

        if(heightsLength==1)
        return heights[0];

        int[] prevSmaller=new int[heightsLength];
        int[] nextSmaller=new int[heightsLength];

        computeNextSmaller(heights,nextSmaller);
        computePrevSmaller(heights,prevSmaller);

        for(int counter=0;counter<heightsLength;counter++)
        {
            ans=Math.max(ans,(nextSmaller[counter]-prevSmaller[counter]-1)*heights[counter]);
        }
        return ans;


    }
}