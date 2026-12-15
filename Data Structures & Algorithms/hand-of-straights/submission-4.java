class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) 
    {
        int handLength=hand.length;
        if(handLength % groupSize!=0)
        return false;

        TreeMap<Integer,Integer> treeMap=new TreeMap<>();
        for(int val:hand)
        treeMap.put(val,1+treeMap.getOrDefault(val,0));

        for(int start:treeMap.keySet())
        {
            while(treeMap.get(start)>0)
            {
                for(int counter=0;counter<groupSize;counter++)
                {
                    int goal=counter+start;
                    int newFreq= treeMap.getOrDefault(goal,0)-1;

                    if(newFreq<0)
                    return false;

                    treeMap.put(goal,newFreq);
                }
            }
        }
            return true;
    }
}