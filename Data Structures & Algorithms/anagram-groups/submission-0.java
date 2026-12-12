class Solution {
    public List<List<String>> groupAnagrams(String[] strs)
    {
      int strsLength=strs.length;
      Map<Map<Character,Integer>,List<String>>mainMap=new HashMap<>();
      for(String str:strs)
      {
        Map<Character,Integer>map=new HashMap<>();
        for(int counter=0;counter<str.length();counter++)
        {
            char ch=str.charAt(counter);
            map.put(ch,1+map.getOrDefault(ch,0));
        }
        mainMap.computeIfAbsent(map,k->new ArrayList<>()).add(str);
      }
      List<List<String>>finalList=new ArrayList<>();
      for(List<String>list:mainMap.values())
      {
        finalList.add(list);
      }
      return finalList;

      

    }
}