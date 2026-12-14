class Solution {
    public List<List<String>> groupAnagrams(String[] strs)
    {
        Map<Map<Character,Integer>,List<String>> ansMap=new HashMap<>();

        for(String str:strs)
        {
            Map<Character,Integer> map=new HashMap<>();
            for(int counter=0;counter<str.length();counter++)
            {
                char ch=str.charAt(counter);
                map.put(ch,1+map.getOrDefault(ch,0));
            }
             List<String> list=new ArrayList<>();
            if(ansMap.containsKey(map)==false)
            {
                list.add(str);
                ansMap.put(map,list);
            }


            else
            {
                list=ansMap.get(map);
                list.add(str);
                ansMap.put(map,list);
            }
        }

        List<List<String>> ansList=new ArrayList<>();
       for(List<String>list:ansMap.values())
        {
            ansList.add(list);
        }

        return ansList;
    }
}