class Solution 
{
    Set<String> set=new HashSet<>();
    int dp[]=new int[301];
    private boolean canBreak(String s,int index)
    {
        if(index>=s.length())
        return true;

        if(dp[index]!=-1)
        {
            if(dp[index]==1)
            return true;

            return false;
        }

        StringBuilder sb=new StringBuilder();
        for(int counter=index;counter<s.length();counter++)
        {
            sb.append(s.charAt(counter));
            if(set.contains(sb.toString()))
            {
            if(canBreak(s,counter+1)==true)
            {
              dp[counter]=1;  
              return true;
            }
            }
        }
        dp[index]=0;
        return false;
    }
    public boolean wordBreak(String s, List<String> wordDict) 
    {
        Arrays.fill(dp,-1);

        for(String str:wordDict)
        set.add(str);

        return canBreak(s,0);


    }
}