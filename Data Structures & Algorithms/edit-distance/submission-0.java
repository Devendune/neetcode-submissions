class Solution 
{
    int[][] dp=new int[501][501];
    private int calcMinDistance(String word1,String word2,int firstCounter,int secondCounter)
    {
        if(firstCounter==word1.length())
        return word2.length()-secondCounter;

        if(secondCounter==word2.length())
        return word1.length()-firstCounter;

        if(dp[firstCounter][secondCounter]!=-1)
        return dp[firstCounter][secondCounter];

        if(word1.charAt(firstCounter)==word2.charAt(secondCounter))
        return calcMinDistance(word1,word2,firstCounter+1,secondCounter+1);

        int deleteChar=1+calcMinDistance( word1,word2,firstCounter+1,secondCounter);
        int insertChar=1+calcMinDistance( word1,word2,firstCounter,secondCounter+1);
        int replaceChar=1+calcMinDistance( word1,word2,firstCounter+1,secondCounter+1);

        return  dp[firstCounter][secondCounter]=Math.min(insertChar,Math.min(deleteChar,replaceChar));
    }
    public int minDistance(String word1, String word2) 
    {
        int firstCounter=0;
        int secondCounter=0;

        for(int[] arr:dp)
        Arrays.fill(arr,-1);

        return calcMinDistance( word1,word2,firstCounter,secondCounter);  
    }
}