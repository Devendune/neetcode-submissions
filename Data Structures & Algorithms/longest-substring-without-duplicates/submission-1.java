class Solution 
{
    public int lengthOfLongestSubstring(String s) 
    {
        int stringLength=s.length();
        int startCounter=0;
        int endCounter=0;
        Map<Character,Integer> map=new HashMap<>();
        int ansLength=0;

        while(endCounter<stringLength)
        {
            char ch=s.charAt(endCounter);
            map.put(ch,1+map.getOrDefault(ch,0));            
            while(map.get(s.charAt(endCounter))>1)
            {
                if(map.get(s.charAt(startCounter))==1)
                map.remove(s.charAt(startCounter));

                else
                map.put(s.charAt(startCounter),map.get(s.charAt(startCounter))-1);
                
                startCounter++;
            }
            ansLength=Math.max(ansLength,endCounter-startCounter+1);
            endCounter++;
        }
        return ansLength;
    }
}