class Solution {
    public String reorganizeString(String s) 
    {
        int stringLength=s.length();
        Map<Character,Integer> map=new HashMap<>();
        for(int counter=0;counter<s.length();counter++)
        {
            char ch=s.charAt(counter);
            map.put(ch,1+map.getOrDefault(ch,0));
        }
      PriorityQueue<Map.Entry<Character,Integer>> pq=new PriorityQueue<>((a,b)->Integer.compare(b.getValue(),a.getValue()));

        pq.addAll(map.entrySet());
        StringBuilder sb=new StringBuilder();
        while(pq.size()>1)
        {
            Map.Entry<Character,Integer> entry=pq.poll();
            Map.Entry<Character,Integer> secondEntry=pq.poll();
            char firstChar=entry.getKey();
            int firstValue=entry.getValue();

            char secondChar=secondEntry.getKey();
            int secondValue=secondEntry.getValue();
            sb.append(firstChar);
            sb.append(secondChar);

            if(firstValue-1>0)
            pq.add(Map.entry(firstChar,firstValue-1));

            if(secondValue-1>0)
            pq.add(Map.entry(secondChar,secondValue-1));
        }
        if(pq.size()>0)
        {
        if(pq.peek().getValue()>1)
        return "";

        sb.append(pq.peek().getKey());
        }
        return sb.toString();
    }
}


