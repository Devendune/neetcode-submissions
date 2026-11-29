class Solution 
{
    int[] dp=new int[1001];
    private int decodeString(String s,int index)
    {
        if(index>=s.length())
        return 1;

        if(s.charAt(index)=='0')
        return 0;

        if(dp[index]!=-1)
        return dp[index];

        int ways=0,num=0;
        for(int counter=index;counter<s.length();counter++)
        {
            char ch=s.charAt(counter);
            num=(num*10)+ch-'0';
            if(num>=1 && num<=26)
            ways+=decodeString(s,counter+1);
        }
        return dp[index]=ways;
    }
    public int numDecodings(String s) 
    {
        Arrays.fill(dp,-1);

        int stringSize=s.length();
        return decodeString(s,0);
    }
}