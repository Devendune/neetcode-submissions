class StockSpanner 
{
    Stack<int[]> stack;
    int currCounter=0;
    public StockSpanner() 
    {
        stack=new Stack<>();    
    }
    
    public int next(int price) 
    {
        while(stack.size()!=0 && price>=stack.peek()[0])
        {
            stack.pop();
        }
        int ans=0;
        if(stack.size()==0)
        ans=currCounter+1;

        else
        ans=currCounter-stack.peek()[1];

        stack.push(new int[]{price,currCounter});
        currCounter+=1;

        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */