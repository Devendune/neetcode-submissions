class Solution {
    public int leastInterval(char[] tasks, int n) 
    {
        int time=0;

        int[] freqArr = new int[26];
        for (char t : tasks) freqArr[t - 'A']++;

        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());

        for(int freq: freqArr)
        {
            if(freq>0)
            pq.add(freq);
        }

        while(pq.size()!=0)
        {
            int run=0;
            List<Integer> waitingList=new ArrayList<>();
            for(int counter=1;counter<=n+1;counter++)
            {
            if(pq.size()>0)
             {
                int freq=pq.poll();
                freq--;
                run++;
                if(freq>0)
                waitingList.add(freq);
             }
            }

            pq.addAll(waitingList);
              if(pq.size()==0)
                time+=run;

                else
                time+=n+1;

        }
      

        return time;
    }
}