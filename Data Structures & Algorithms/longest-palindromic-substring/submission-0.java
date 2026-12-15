public class Solution 
{
    int[][] dp=new int[1001][1001];
   private boolean isPalindrome(String s,int start,int end)
    {
        if(dp[start][end]!=-1)
        return dp[start][end] ==1 ? true : false;
        
        while(start<end)
        {
            if(s.charAt(start)!=s.charAt(end))
            return false;

            start++;
            end--;
        }
        return true;
    }
    public String longestPalindrome(String s) 
    {
        int maxLength=Integer.MIN_VALUE;
        String answer="";

        for(int[] arr:dp)
        Arrays.fill(arr,-1);

        for(int startCounter=0;startCounter<s.length();startCounter++)
        {
            for(int endCounter=startCounter;endCounter<s.length();endCounter++)
            {
                if(isPalindrome(s,startCounter,endCounter) && maxLength<endCounter-startCounter+1)
                {
                    maxLength=Math.max(maxLength,endCounter-startCounter+1);
                    answer=s.substring(startCounter,endCounter+1);
                }
            }
        }
        return answer;
    }
}