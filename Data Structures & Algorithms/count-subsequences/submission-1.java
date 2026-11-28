class Solution 
{
    int[][] dp=new int[1001][1001];
    private int countSubsequence(String s,String t,int firstCounter,int secondCounter)
    {
        if(secondCounter>=t.length())
        return 1;

        if(firstCounter>=s.length())
        return 0;

        if(dp[firstCounter][secondCounter]!=-1)
        return dp[firstCounter][secondCounter];

        int pick=0,notPick=0;
     if(s.charAt(firstCounter)==t.charAt(secondCounter))
     {
        return dp[firstCounter][secondCounter]=countSubsequence(s,t,firstCounter+1,secondCounter)+countSubsequence(s,t,firstCounter+1,secondCounter+1);
     }
     else
     return dp[firstCounter][secondCounter]=countSubsequence(s,t,firstCounter+1,secondCounter);      
    }
    public int numDistinct(String s, String t) 
    {
        for(int arr[]:dp)
        Arrays.fill(arr,-1);

        return countSubsequence(s,t,0,0);
    }
}